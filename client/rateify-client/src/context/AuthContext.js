import React, { createContext, useState, useContext, useEffect } from "react";
import { jwtDecode } from "jwt-decode"; // corrected import (no braces)
import { getClientCredentialsToken } from "../api/spotifyApi";

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null); // username + roles from token
  const [userObject, setUserObject] = useState(null); // full user from backend
  const [clientCredentialsToken, setClientCredentialsToken] = useState(null);

  async function fetchUserByUsername(username) {
    try {
      const response = await fetch(`http://localhost:8080/api/user/username/${username}`);
      if (!response.ok) throw new Error("Failed to fetch user");
      return await response.json();
    } catch (error) {
      console.error("Error fetching user:", error);
      return null;
    }
  }

  // On mount, check for token, decode, set user, then fetch full user object
  useEffect(() => {
    const token = localStorage.getItem("jwt_token");
    if (token) {
      try {
        const decoded = jwtDecode(token);
        const basicUser = {
          username: decoded.sub,
          roles: typeof decoded.authorities === "string"
            ? decoded.authorities.split(",")
            : decoded.authorities || [],
        };
        setUser(basicUser);

        fetchUserByUsername(basicUser.username).then(fullUser => {
          setUserObject(fullUser);
        });
      } catch {
        setUser(null);
        setUserObject(null);
      }
    }
  }, []);

  // Login receives JWT token, decode, set user and fetch full user object
  async function onLogin(token) {
    localStorage.setItem("jwt_token", token);

    try {
      const decoded = jwtDecode(token);
      const basicUser = {
        username: decoded.sub,
        roles: typeof decoded.authorities === "string"
          ? decoded.authorities.split(",")
          : decoded.authorities || [],
      };
      setUser(basicUser);

      const fullUser = await fetchUserByUsername(basicUser.username);
      setUserObject(fullUser);

      console.log("Logged in user:", basicUser, fullUser);
    } catch (err) {
      console.error("Invalid token or user fetch error", err);
      setUser(null);
      setUserObject(null);
    }
  }

  function logout() {
    localStorage.removeItem("jwt_token");
    setUser(null);
    setUserObject(null);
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
    <AuthContext.Provider value={{  setUser, setUserObject, user, userObject, clientCredentialsToken, onLogin, logout, refreshClientCredentialsToken }}>
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  return useContext(AuthContext);
}
