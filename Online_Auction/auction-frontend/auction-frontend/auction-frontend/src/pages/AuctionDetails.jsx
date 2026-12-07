import React from "react";
import { useEffect, useState } from "react";
import { Link, useParams } from "react-router-dom";
import { getAuction, placeBid } from "../api";

const money = (v) => `₹${Number(v ?? 0).toLocaleString("en-IN")}`;
export default function AuctionDetails() {
  const { id } = useParams();
  const [auction, setAuction] = useState(null);
  const [amount, setAmount] = useState("");
  const [userId, setUserId] = useState("");
  const [message, setMessage] = useState("");
  const [error, setError] = useState("");
  useEffect(() => { getAuction(id).then(({ data }) => setAuction(data)).catch(() => setError("Could not load this auction. Check the GET /auctions/{id} endpoint.")); }, [id]);
  async function submitBid(e) {
    e.preventDefault(); setMessage(""); setError("");
    try {
      await placeBid({ amount: Number(amount), userId: Number(userId), auctionId: Number(id) });
      setMessage("Your bid was submitted successfully.");
      const { data } = await getAuction(id); setAuction(data);
      setAmount("");
    } catch (err) { setError(err.response?.data?.message || err.response?.data || "Bid failed. Check user ID, auction ID, bid amount and backend validation."); }
  }
  if (!auction && !error) return <div className="notice page-section">Loading auction…</div>;
  if (error && !auction) return <div className="notice error-notice page-section">{String(error)} <Link to="/auctions">Back to auctions</Link></div>;
  const current = auction.currentPrice ?? auction.startingPrice ?? 0;
  return <section className="detail-layout page-section">
    <div className="detail-art"><span>✦</span><div>◇</div><small>AUCTION ITEM</small></div>
    <div className="detail-info"><Link className="back-link" to="/auctions">← Back to auctions</Link><div className="eyebrow dark-eyebrow">AUCTION #{auction.id ?? id}</div><h1>{auction.productName ?? auction.title ?? "Auction item"}</h1><p className="detail-description">{auction.description || "No description provided for this item."}</p>
      <div className="price-panel"><small>Current bid</small><strong>{money(current)}</strong><span>Status: {auction.status ?? "Not specified"}</span></div>
      <form className="form-card bid-form" onSubmit={submitBid}><h3>Place your bid</h3><label>Your user ID<input required type="number" min="1" value={userId} onChange={(e) => setUserId(e.target.value)} placeholder="Enter your registered user ID" /></label><label>Bid amount (₹)<input required type="number" min={Number(current) + 1} value={amount} onChange={(e) => setAmount(e.target.value)} placeholder={`More than ${current}`} /></label><button className="button button-dark" type="submit">Submit bid ↗</button>{message && <p className="success-message">{message}</p>}{error && <p className="form-error">{String(error)}</p>}<small className="hint">Your bid must be higher than the current price. Sellers cannot bid on their own auction.</small></form>
    </div>
  </section>;
}
