import React from "react";
import { useState } from "react";
import { createAuction } from "../api";

export default function CreateAuction() {
  const [form, setForm] = useState({
    productName: "",
    description: "",
    startingPrice: "",
    endTime: "",
    sellerId: ""
  });

  const [message, setMessage] = useState("");
  const [error, setError] = useState("");

  const change = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value
    });
  };

  async function submit(e) {
    e.preventDefault();

    setMessage("");
    setError("");

    const payload = {
      productName: form.productName,
      description: form.description,
      startingPrice: Number(form.startingPrice),
      endTime: form.endTime,
      sellerId: Number(form.sellerId)
    };

    try {
      await createAuction(payload);

      setMessage("Auction created successfully.");

      setForm({
        productName: "",
        description: "",
        startingPrice: "",
        endTime: "",
        sellerId: ""
      });
    } catch (err) {
      setError(
        err.response?.data?.message ||
        err.response?.data?.error ||
        "Could not create auction. Please check your details."
      );
    }
  }

  return (
    <section className="form-page page-section">
      <div className="form-intro">
        <div className="eyebrow dark-eyebrow">SELL ON BIDORA</div>

        <h1 className="page-title">
          Create an auction<span>.</span>
        </h1>

        <p>Give your item a listing and let the bidding begin.</p>

        <div className="form-side-note">
          A great listing starts with clear details, a fair starting price
          and enough time for bidders to discover it.
        </div>
      </div>

      <form className="form-card main-form" onSubmit={submit}>
        <h2>Item details</h2>

        <label>
          Product name
          <input
            name="productName"
            required
            value={form.productName}
            onChange={change}
            placeholder="e.g. Vintage camera"
          />
        </label>

        <label>
          Description
          <textarea
            name="description"
            required
            rows="4"
            value={form.description}
            onChange={change}
            placeholder="Describe your item…"
          />
        </label>

        <div className="form-row">
          <label>
            Starting price (₹)
            <input
              name="startingPrice"
              required
              type="number"
              min="1"
              value={form.startingPrice}
              onChange={change}
            />
          </label>

          <label>
            Seller ID
            <input
              name="sellerId"
              required
              type="number"
              min="1"
              value={form.sellerId}
              onChange={change}
            />
          </label>
        </div>

        <label>
          Auction end date and time
          <input
            name="endTime"
            required
            type="datetime-local"
            value={form.endTime}
            onChange={change}
          />
        </label>

        <button className="button button-dark" type="submit">
          Publish auction ↗
        </button>

        {message && (
          <p className="success-message">{message}</p>
        )}

        {error && (
          <p className="form-error">{String(error)}</p>
        )}

        <small className="hint">
          Enter a valid seller ID and an auction end time in the future.
        </small>
      </form>
    </section>
  );
}
