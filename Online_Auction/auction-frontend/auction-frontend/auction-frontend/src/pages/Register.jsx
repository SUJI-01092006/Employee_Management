import React from "react";
import { useState } from "react";
import { Link } from "react-router-dom";
import { registerUser } from "../api";

export default function Register() {
  const [form, setForm] = useState({ name: "", email: "", password: "" });
  const [message, setMessage] = useState(""); const [error, setError] = useState("");
  const change = (e) => setForm({ ...form, [e.target.name]: e.target.value });
  async function submit(e) {
    e.preventDefault(); setMessage(""); setError("");
    try { await registerUser(form); setMessage("Registration successful. You can now use your user ID to create auctions or place bids."); setForm({ name: "", email: "", password: "" }); }
    catch (err) { setError(err.response?.data?.message || "Registration failed. Check the POST /users/register path in UserController."); }
  }
  return <section className="auth-wrap page-section"><div className="auth-aside"><div className="eyebrow">JOIN THE MARKETPLACE</div><h1>Your next great find is one bid away.</h1><p>Create an account to start exploring auctions and bidding on items.</p></div><form className="form-card auth-card" onSubmit={submit}><div className="eyebrow dark-eyebrow">CREATE ACCOUNT</div><h2>Get started<span>.</span></h2><label>Full name<input name="name" required value={form.name} onChange={change} placeholder="Your name" /></label><label>Email address<input name="email" required type="email" value={form.email} onChange={change} placeholder="you@example.com" /></label><label>Password<input name="password" required type="password" minLength="6" value={form.password} onChange={change} placeholder="Create a password" /></label><button className="button button-dark" type="submit">Create account ↗</button>{message && <p className="success-message">{message}</p>}{error && <p className="form-error">{String(error)}</p>}<small className="hint">Already registered? Your backend currently needs a login endpoint before we can add real login authentication. <Link to="/auctions">Explore auctions</Link>.</small></form></section>;
}
