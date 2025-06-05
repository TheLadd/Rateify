import React, { createContext, useState, useContext, useEffect } from "react";
import { jwtDecode } from "jwt-decode"; // fixed import
import { getClientCredentialsToken } from "../api/spotifyApi";

const AuthContext = createContext(null);

// Provider component to wrap your app
export function AuthProvider({ children }) {
  const [user, setUser] = useState(null); // store user info here
  const [clientCredentialsToken, setClientCredentialsToken] = useState(null);

  // On mount, check for token and decode user
  useEffect(() => {
    const token = localStorage.getItem("jwt_token");
    if (token) {
      try {
        const decoded = jwtDecode(token);
        setUser({
          username: decoded.sub,
          roles: typeof decoded.authorities === "string"
            ? decoded.authorities.split(",")
            : decoded.authorities || [],
        });
      } catch {
        setUser(null);
      }
    }
  }, []);

  // Login receives JWT token, decode and set user
  function onLogin(token) {
    localStorage.setItem("jwt_token", token);

    try {
      const decoded = jwtDecode(token);
      const user = {
        username: decoded.sub,
        roles: typeof decoded.authorities === "string"
          ? decoded.authorities.split(",")
          : decoded.authorities || [],
      };
      setUser(user);
      console.log(user);
    } catch (err) {
      console.error("Invalid token", err);
      setUser(null);
    }
  }


  function logout() {
    localStorage.removeItem("jwt_token");
    setUser(null);
  }

  async function refreshClientCredentialsToken() {
    return getClientCredentialsToken()
      .then(token => {
        localStorage.setItem("spotifyClientCredentialsToken", token);
        setClientCredentialsToken(token);
      });
  }

  useEffect(() => {
    refreshClientCredentialsToken();
  }, []);

  return (
    <AuthContext.Provider value={{ user, clientCredentialsToken, onLogin, logout, refreshClientCredentialsToken }}>
      {children}
    </AuthContext.Provider>
  );
}

// Custom hook for convenience
export function useAuth() {
  return useContext(AuthContext);
}
