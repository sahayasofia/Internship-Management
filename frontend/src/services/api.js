import axios from "axios";

export const API_BASE_URL =
    import.meta.env.VITE_API_URL || "https://internsphere-se2d.onrender.com/api";

const api = axios.create({
    baseURL: API_BASE_URL,
    // Fail instead of spinning forever when the server does not answer
    timeout: 20000,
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

export default api;