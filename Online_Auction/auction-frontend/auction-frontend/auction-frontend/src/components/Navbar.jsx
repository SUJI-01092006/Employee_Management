import React from "react";
import { NavLink, Link } from "react-router-dom";

export default function Navbar() {
  return (
    <header className="navbar">
      <div className="nav-inner">
        <Link to="/" className="brand"><span className="brand-mark">B</span> bidora<span>.</span></Link>
        <nav>
          <NavLink to="/" end>Home</NavLink>
          <NavLink to="/auctions">Explore auctions</NavLink>
          <NavLink to="/create-auction">Sell an item</NavLink>
          <NavLink to="/my-bids">My bids</NavLink>
        </nav>
        <Link to="/register" className="nav-cta">Get started <span>↗</span></Link>
      </div>
    </header>
  );
}
