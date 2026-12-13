import axios from "axios";
import toast from "react-hot-toast";

// Backend API address.
// - VITE_API_URL, if set (e.g. in Vercel → Settings → Environment Variables), always wins.
// - Production builds otherwise use the deployed Render backend.
// - Local development (npm run dev) otherwise uses the local backend.
const PRODUCTION_API_URL = "https://internship-management-x748.onrender.com/api";
const LOCAL_API_URL = "http://localhost:8081/api";

export const API_BASE_URL =
    import.meta.env.VITE_API_URL ||
    (import.meta.env.PROD ? PRODUCTION_API_URL : LOCAL_API_URL);

const api = axios.create({
    baseURL: API_BASE_URL,
    // Fail instead of spinning forever when the server does not answer.
    // 60s leaves room for a free-tier cloud backend waking up from sleep.
    timeout: 60000,
});

api.interceptors.request.use(
    (config) => {
        const token = localStorage.getItem("token");

        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }

        return config;
    },
    (error) => Promise.reject(error)
);

// ---------------------------------------------------------------------------
// Free-tier cloud backends (Render) sleep when idle and need up to ~2 minutes
// to start again. While waking, requests fail with a network error or a
// 502/503 from the host's proxy. In production, retry those quietly for a
// while and show one notice, instead of failing on the first try.
// ---------------------------------------------------------------------------
const WAKE_RETRY_WINDOW_MS = 150000; // keep retrying for up to 2.5 minutes
const WAKE_RETRY_DELAY_MS = 5000;    // wait between attempts
const WAKE_TOAST_ID = "server-wake";

function isServerWaking(error) {
    if (!import.meta.env.PROD || !error.config) return false;
    if (axios.isCancel(error)) return false;
    if (!error.response) return true; // network error / timeout / proxy without CORS headers
    const status = error.response.status;
    const method = (error.config.method || "get").toLowerCase();
    // 504 may mean the request did reach the app, so only retry it for reads
    return status === 502 || status === 503 || (status === 504 && method === "get");
}

const sleep = (ms) => new Promise((resolve) => setTimeout(resolve, ms));

api.interceptors.response.use(
    (response) => {
        if (response.config.__wakeRetryStart) {
            toast.dismiss(WAKE_TOAST_ID);
        }
        return response;
    },
    async (error) => {
        const config = error.config;

        if (isServerWaking(error)) {
            config.__wakeRetryStart = config.__wakeRetryStart || Date.now();

            if (Date.now() - config.__wakeRetryStart < WAKE_RETRY_WINDOW_MS) {
                toast.loading("Waking up the server… this can take up to a minute.", {
                    id: WAKE_TOAST_ID,
                });
                await sleep(WAKE_RETRY_DELAY_MS);
                return api(config);
            }
        }

        if (config?.__wakeRetryStart) {
            toast.dismiss(WAKE_TOAST_ID);
        }

        // A 401 on a request that carried a token means the session expired or the
        // token is no longer valid: log out and go to the matching login page.
        const hadToken = !!config?.headers?.Authorization;
        const isLoginCall = config?.url?.includes("/auth/");

        if (error.response?.status === 401 && hadToken && !isLoginCall) {
            const wasAdmin = localStorage.getItem("role") === "ADMIN";
            localStorage.removeItem("token");
            localStorage.removeItem("userId");
            localStorage.removeItem("fullName");
            localStorage.removeItem("role");
            window.location.assign(wasAdmin ? "/admin/login" : "/login");
        }

        return Promise.reject(error);
    }
);

export default api;
