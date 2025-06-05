import React from "react";
import { Link } from "react-router-dom";

const mockUserReviews = [
  {
    id: 1,
    song: "Levitating",
    artist: "Dua Lipa",
    text: "Catchy, perfect for any party!",
    likes: 12,
  },
  {
    id: 2,
    song: "Save Your Tears",
    artist: "The Weeknd",
    text: "Emotional and smooth vibes.",
    likes: 8,
  },
  {
    id: 3,
    song: "Peaches",
    artist: "Justin Bieber",
    text: "Fun, upbeat, and lighthearted.",
    likes: 5,
  },
];

const mockTrendingReviews = [
  {
    id: 101,
    user: "musicFan21",
    song: "Blinding Lights",
    artist: "The Weeknd",
    text: "Incredible retro vibes. This track lives rent-free in my head.",
    likes: 32,
  },
  {
    id: 102,
    user: "vinylGuru",
    song: "Random Access Memories",
    artist: "Daft Punk",
    text: "The production on this album is timeless. Pure ear candy.",
    likes: 27,
  },
];

function LoggedInHome({ user }) {
  return (
    <div className="container py-5">

      {/* Welcome */}
      <section className="mb-5 text-center">
        <h1 className="display-4 fw-bold home-hero-title">
          Welcome back, <span>{user.username}</span>!
        </h1>
        <p className="lead home-hero-subtitle">
          Ready to rate some music or check out the latest reviews?
        </p>
        <Link to="/reviews/new" className="btn like-btn liked mt-3">
          Write a New Review
        </Link>
      </section>

      {/* Your Recent Reviews */}
      <section className="mb-5">
        <h3 className="home-feature-title mb-4">Your Latest Reviews</h3>
        {mockUserReviews.length === 0 ? (
          <p className="home-feature-text">You haven't written any reviews yet.</p>
        ) : (
          mockUserReviews.map((review) => (
            <div key={review.id} className="card featured-review mb-3">
              <div className="card-body">
                <strong className="username">@{user.username}</strong> on <em>"{review.song}"</em> by {review.artist}
                <p className="review-message">{review.text}</p>
                <span className="badge bg-success">{review.likes} Likes</span>
                {/* Optional: edit/delete buttons here */}
              </div>
            </div>
          ))
        )}
      </section>

      {/* Trending Reviews */}
      <section className="mb-5">
        <h3 className="home-feature-title mb-4">Trending Reviews</h3>
        {mockTrendingReviews.map((review) => (
          <div key={review.id} className="card featured-review mb-3">
            <div className="card-body">
              <strong className="username">@{review.user}</strong> on <em>"{review.song}"</em> by {review.artist}
              <p className="review-message">{review.text}</p>
              <span className="badge bg-success">{review.likes} Likes</span>
            </div>
          </div>
        ))}
      </section>

    </div>
  );
}

export default LoggedInHome;
