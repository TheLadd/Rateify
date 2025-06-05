import React from "react";
import { Link } from "react-router-dom";

export default function AccessDenied() {
  return (
    <div className="container text-center mt-5">
      <h1 className="display-4 text-danger">Access Denied</h1>
      <p className="lead">You do not have permission to view this page.</p>
      <Link to="/" className="btn btn-primary">
        Go to Homepage
      </Link>
    </div>
  );
}
