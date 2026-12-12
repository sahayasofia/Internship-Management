import axios from "axios";

// Set VITE_API_URL to your backend, e.g. https://your-backend.onrender.com/api
// (in Vercel: Project → Settings → Environment Variables).
// Without it, the local development backend is used.
export const API_BASE_URL =
    import.meta.env.VITE_API_URL || "http://localhost:8081/api";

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

// A 401 on a request that carried a token means the session expired or the
// token is no longer valid: log out and go to the matching login page.
api.interceptors.response.use(
    (response) => response,
    (error) => {
        const hadToken = !!error.config?.headers?.Authorization;
        const isLoginCall = error.config?.url?.includes("/auth/");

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
