import React from "react";
import { useEffect, useState } from "react";
import { getAuctions } from "../api";
import AuctionCard from "../components/AuctionCard";

export default function Auctions() {
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [search, setSearch] = useState("");
  useEffect(() => {
    getAuctions().then(({ data }) => setItems(Array.isArray(data) ? data : (data?.content || [])))
      .catch(() => setError("Unable to load auctions. Verify your backend endpoint and that Spring Boot is running."))
      .finally(() => setLoading(false));
  }, []);
  const filtered = items.filter((a) => (a.productName ?? a.title ?? "").toLowerCase().includes(search.toLowerCase()));
  return <section className="section page-section">
    <div className="eyebrow dark-eyebrow">THE MARKETPLACE</div><h1 className="page-title">Explore auctions<span>.</span></h1>
    <div className="toolbar"><p>Find something worth bidding for.</p><input className="search-input" placeholder="Search items…" value={search} onChange={(e) => setSearch(e.target.value)} /></div>
    {loading ? <div className="notice">Loading auction listings…</div> : error ? <div className="notice error-notice">{error}</div> : filtered.length ? <div className="auction-grid">{filtered.map((a) => <AuctionCard key={a.id ?? a.auctionId} auction={a} />)}</div> : <div className="notice">No matching auctions found.</div>}
  </section>;
}
