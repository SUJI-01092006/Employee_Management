import React from "react";
import { useState } from "react";
import { getBids } from "../api";

export default function MyBids() {
  const [bids, setBids] = useState(null); const [error, setError] = useState("");
  async function load() {
    setError("");
    try { const { data } = await getBids(); setBids(Array.isArray(data) ? data : (data?.content || [])); }
    catch { setError("Could not load bids. Check whether your BidController provides GET /api/bids."); }
  }
  return <section className="section page-section"><div className="eyebrow dark-eyebrow">YOUR ACTIVITY</div><h1 className="page-title">Bid history<span>.</span></h1><div className="toolbar"><p>Review bids stored in your database.</p><button className="button button-dark" onClick={load}>Load bid history ↗</button></div>
    {error && <div className="notice error-notice">{error}</div>}
    {bids && (bids.length ? <div className="table-wrap"><table><thead><tr><th>Bid ID</th><th>Auction</th><th>Bidder</th><th>Amount</th><th>Bid time</th></tr></thead><tbody>{bids.map((b) => <tr key={b.id ?? b.bidId}><td>#{b.id ?? b.bidId}</td><td>{b.auction?.productName ?? b.auctionId ?? "—"}</td><td>{b.user?.name ?? b.userId ?? "—"}</td><td>₹{Number(b.amount ?? 0).toLocaleString("en-IN")}</td><td>{b.bidTime ? new Date(b.bidTime).toLocaleString() : "—"}</td></tr>)}</tbody></table></div> : <div className="notice">No bids were returned by the backend.</div>)}
  </section>;
}
