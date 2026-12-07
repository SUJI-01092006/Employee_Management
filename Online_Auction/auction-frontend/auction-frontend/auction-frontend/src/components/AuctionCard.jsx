import React from "react";
import { Link } from "react-router-dom";

const money = (value) => `₹${Number(value ?? 0).toLocaleString("en-IN")}`;

export default function AuctionCard({ auction }) {
  const id = auction.id ?? auction.auctionId;
  const name = auction.productName ?? auction.title ?? "Auction item";
  const price = auction.currentPrice ?? auction.startingPrice ?? 0;
  const status = auction.status ?? "ACTIVE";
  return (
    <article className="auction-card">
      <div className="product-art"><span className="art-spark">✦</span><span className="art-label">LIVE AUCTION</span><div className="product-placeholder">◇</div></div>
      <div className="auction-card-body">
        <div className="card-topline"><span className="status-dot">{String(status).toUpperCase()}</span><span className="muted">#{id}</span></div>
        <h3>{name}</h3>
        <p className="card-description">{auction.description || "Discover this item and place your bid before the auction closes."}</p>
        <div className="card-price-row"><div><small>Current price</small><strong>{money(price)}</strong></div><Link to={`/auctions/${id}`} className="round-arrow" aria-label="View auction">↗</Link></div>
      </div>
    </article>
  );
}
