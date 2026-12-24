import { apiClient } from "./client";

export const createScanner = (payload) =>
  apiClient.post("/scanner/createScanner", payload).then((res) => res.data);

export const updateScanner = (id, payload) =>
  apiClient.put(`/scanner/updateScanner/${id}`, payload).then((res) => res.data);

export const deleteScanner = (id) =>
  apiClient.delete(`/scanner/deleteScanner/${id}`).then((res) => res.data);

export const getMyScanners = () =>
  apiClient.get("/scanner/getMyScanners").then((res) => res.data);

export const getScannerById = (id) =>
  apiClient.get(`/scanner/getScannerById/${id}`).then((res) => res.data);

export const runScanner = (id) =>
  apiClient.get(`/scanner/runScanner/${id}`).then((res) => res.data);

export const exportScannerExcel = async (id, scannerName = "scan") => {
  const res = await apiClient.get(`/scanner/export/excel/${id}`, {
    responseType: "blob",
  });
  const url = window.URL.createObjectURL(new Blob([res.data]));
  const link = document.createElement("a");
  link.href = url;
  link.setAttribute(
    "download",
    `${scannerName.replace(/\s+/g, "-").toLowerCase()}-results.xlsx`
  );
  document.body.appendChild(link);
  link.click();
  link.remove();
  window.URL.revokeObjectURL(url);
};
