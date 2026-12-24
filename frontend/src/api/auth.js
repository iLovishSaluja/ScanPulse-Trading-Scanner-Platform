import { apiClient } from "./client";

export const registerUser = (payload) =>
  apiClient.post("/auth/register", payload).then((res) => res.data);

export const loginUser = (payload) =>
  apiClient.post("/auth/login", payload).then((res) => res.data);
