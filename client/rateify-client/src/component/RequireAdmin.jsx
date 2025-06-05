import React from "react";
import { Navigate, useLocation } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

export default function RequireAdmin({ children }) {
    const { user } = useAuth();
    const location = useLocation();

    // Still checking (user hasn't loaded yet)
    if (user === null) {
        const token = localStorage.getItem("jwt_token");
        if (!token) {
            // Not logged in at all
            return <Navigate to="/login" replace />;
        }
        // Still loading user info from token
        return null;
    }

    // Not logged in
    if (!user) {
        return <Navigate to="/login" state={{ from: location }} replace />;
    }

    // Logged in but not admin
    if (!user.roles.includes("ROLE_ADMIN")) {
        return <Navigate to="/access-denied" replace />;
    }

    return children;
}
