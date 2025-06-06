import React from "react";
import { Link } from "react-router-dom";

export default function AccessDenied() {
  return (
    <div className="access-denied-wrapper">
      <div className="user-card access-denied-card">
        <h2 className="access-denied-title">Access Denied</h2>
        <p className="access-denied-message">
          You do not have permission to view this page.
        </p>
        <Link to="/" className="btn btn-success w-100">
          Go to Homepage
        </Link>
      </div>
    </div>
  );
}
