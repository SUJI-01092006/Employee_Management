import React from "react";
import { Routes, Route } from "react-router-dom";
import Navbar from "./components/Navbar";
import Home from "./pages/Home";
import Auctions from "./pages/Auctions";
import AuctionDetails from "./pages/AuctionDetails";
import CreateAuction from "./pages/CreateAuction";
import Register from "./pages/Register";
import MyBids from "./pages/MyBids";
import Footer from "./components/Footer";

export default function App() {
  return (
    <>
      <Navbar />
      <main className="page-shell">
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/auctions" element={<Auctions />} />
          <Route path="/auctions/:id" element={<AuctionDetails />} />
          <Route path="/create-auction" element={<CreateAuction />} />
          <Route path="/register" element={<Register />} />
          <Route path="/my-bids" element={<MyBids />} />
          <Route path="*" element={<div className="empty-state"><h2>Page not found</h2><a className="button" href="/">Go home</a></div>} />
        </Routes>
      </main>
      <Footer />
    </>
  );
}
