import axios from "axios";

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || "http://localhost:8080";

export const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: { "Content-Type": "application/json" },
});

// Attach the JWT to every request once the user is logged in.
apiClient.interceptors.request.use((config) => {
  const token = localStorage.getItem("accessToken");
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

// Normalize backend error shape (ErrorResponse: { message, validationErrors, ... })
// into a single readable string so every page can handle errors the same way.
apiClient.interceptors.response.use(
  (response) => response,
  (error) => {
    const data = error?.response?.data;
    let message = "Something went wrong. Please try again.";

    if (data?.validationErrors && Object.keys(data.validationErrors).length > 0) {
      message = Object.values(data.validationErrors).join(" · ");
    } else if (data?.message) {
      message = data.message;
    } else if (error?.message) {
      message = error.message;
    }

    if (error?.response?.status === 401) {
      localStorage.removeItem("accessToken");
      localStorage.removeItem("refreshToken");
      localStorage.removeItem("username");
      localStorage.removeItem("email");
    }

    return Promise.reject({ ...error, friendlyMessage: message });
  }
);

export default API_BASE_URL;
