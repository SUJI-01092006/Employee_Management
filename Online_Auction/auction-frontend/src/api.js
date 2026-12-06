import axios from "axios";

// Change this URL only if your Spring Boot server uses another port/path.
const api = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || "http://localhost:8080/api",
  headers: { "Content-Type": "application/json" }
});

// API paths are centralized here. If your @RequestMapping paths differ,
// update these functions to match your Java controllers.
export const getAuctions = () => api.get("/auctions");
export const getAuction = (id) => api.get(`/auctions/${id}`);
export const createAuction = (data) => api.post("/auctions", data);
export const registerUser = (data) => api.post("/users/register", data);
export const placeBid = (data) => api.post("/bids", data);
export const getBids = () => api.get("/bids");

export default api;