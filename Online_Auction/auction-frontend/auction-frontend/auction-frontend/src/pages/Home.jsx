import React from "react";
import { Link } from "react-router-dom";
import { useEffect, useState } from "react";
import { getAuctions } from "../api";
import AuctionCard from "../components/AuctionCard";

export default function Home() {
  const [auctions, setAuctions] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    getAuctions()
      .then(({ data }) => setAuctions(Array.isArray(data) ? data : (data?.content || [])))
      .catch(() => setError("Could not load auctions. Check that Spring Boot is running and the API URL matches your controller."))
      .finally(() => setLoading(false));
  }, []);

  return (
    <>
      <section className="hero">
        <div className="hero-copy">
          <div className="eyebrow"><span className="pulse"></span> THE NEXT BID COULD BE YOURS</div>
          <h1>Find it. <em>Bid on it.</em><br />Make it yours.</h1>
          <p>A smarter place to discover unique finds, compete in real-time auctions, and win the things you love.</p>
          <div className="hero-actions"><Link className="button button-light" to="/auctions">Explore auctions <span>↗</span></Link><Link className="text-link" to="/create-auction">Start selling <span>→</span></Link></div>
          <div className="hero-stats"><div><strong>Live</strong><small>auction listings</small></div><div><strong>Fair</strong><small>competitive bidding</small></div><div><strong>Simple</strong><small>to get started</small></div></div>
        </div>
        <div className="hero-visual"><div className="orbit orbit-one"></div><div className="orbit orbit-two"></div><div className="hero-object">◇</div><div className="floating-tag tag-top"><span>✦</span> Discover rare finds</div><div className="floating-tag tag-bottom"><small>YOUR NEXT WIN</small><strong>Starts with a bid.</strong></div></div>
      </section>
      <section className="section">
        <div className="section-heading"><div><div className="eyebrow dark-eyebrow">HANDPICKED FOR YOU</div><h2>Explore live auctions<span>.</span></h2><p>Real listings fetched from your auction database.</p></div><Link className="text-link dark-link" to="/auctions">View all auctions →</Link></div>
        {loading ? <div className="notice">Loading auctions from your backend…</div> : error ? <div className="notice error-notice">{error}</div> : auctions.length === 0 ? <div className="notice">No auctions found yet. <Link to="/create-auction">Create the first auction →</Link></div> :
          <div className="auction-grid">{auctions.slice(0, 3).map((a) => <AuctionCard key={a.id ?? a.auctionId} auction={a} />)}</div>}
      </section>
      <section className="sell-banner"><div><div className="eyebrow">HAVE SOMETHING TO SELL?</div><h2>Turn your item into<br />someone’s next big find.</h2></div><Link className="button button-light" to="/create-auction">Create an auction ↗</Link></section>
    </>
  );
}
