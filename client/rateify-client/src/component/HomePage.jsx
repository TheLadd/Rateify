
import LoginForm from "./LoginForm";
import UserProfile from "./UserProfileForm";
import UserProfilePage from "./UserProfilePage";
import { useAuth } from "../context/AuthContext";

import React from "react";
import { Link } from "react-router-dom";

function HomePage() {
  return (
    <div className="container py-5">

      {/* Hero Section */}
      <section className="text-center mb-5">
        <h1 className="display-4 fw-bold home-hero-title">
          Welcome to <span>Rateify</span>
        </h1>
        <p className="lead home-hero-subtitle">
          Review songs, albums, and artists. Discover new sounds and share your voice with the world.
        </p>
        <div className="mt-4 home-btn-group">
          <Link to="/register" className="btn like-btn liked">
            Sign Up
          </Link>
          <Link to="/reviews" className="btn like-btn not-liked">
            Browse Reviews
          </Link>
        </div>
      </section>


      {/* Features Section */}
      <section className="row text-center mb-5">
        <div className="col-md-4">
          <h5 className="home-feature-title">✍️ Leave Reviews</h5>
          <p className="home-feature-text">
            Share your honest opinions on your favorite (or least favorite) music.
          </p>
        </div>
        <div className="col-md-4">
          <h5 className="home-feature-title">👍 Like Reviews</h5>
          <p className="home-feature-text">
            Support reviews that resonate with you and help great content rise to the top.
          </p>
        </div>
        <div className="col-md-4">
          <h5 className="home-feature-title">🔍 Explore Content</h5>
          <p className="home-feature-text">
            Find reviews by artist, album, or song and see what others are saying.
          </p>
        </div>
      </section>

      {/* Featured Reviews */}
      <section className="mb-5">
        <h4 className="home-feature-title">🔥 Featured Reviews</h4>

        <div className="card featured-review">
          <div className="card-body">
            <strong className="username">@musicFan21</strong> on <em>"Blinding Lights"</em> by The Weeknd
            <p className="review-message">
              “Incredible retro vibes. This track lives rent-free in my head.”
            </p>
            <span className="badge bg-success">32 Likes</span>
          </div>
        </div>

        <div className="card featured-review">
          <div className="card-body">
            <strong className="username">@vinylGuru</strong> on <em>"Random Access Memories"</em> by Daft Punk
            <p className="review-message">
              “The production on this album is timeless. Pure ear candy.”
            </p>
            <span className="badge bg-success">27 Likes</span>
          </div>
        </div>
      </section>



      {/* Spotify OAuth Tease */}
      <section className="alert spotify-alert mt-5">
        <strong>Connect your Spotify account</strong> after signing in to review your favorite music directly from your library!
      </section>

      {/* Testimonial */}
      <section className="mb-5">
        <blockquote className="blockquote home-testimonial">
          “Finally, a space where music fans like me can speak our minds. Love the vibe!”
        </blockquote>
        <footer className="blockquote-footer home-testimonial-footer">
          – A Passionate Music Reviewer
        </footer>
      </section>

      {/* Footer */}
      <footer className="text-center py-4 mt-5 site-footer">
        <p>
          © 2025 Rateify • <a href="#">Privacy</a> • <a href="#">Terms</a>
        </p>
      </footer>

    </div>
    </>
  );
}

export default HomePage;
