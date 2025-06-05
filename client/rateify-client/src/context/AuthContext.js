import React, { createContext, useState, useContext, useEffect } from "react";
import { getClientCredentialsToken } from "../api/spotifyApi";

// Create the context
const AuthContext = createContext(null);

// Provider component to wrap your app
export function AuthProvider({ children }) {
  const [user, setUser] = useState(null); // store user info here
  const [clientCredentialsToken, setClientCredentialsToken] = useState(null);

  function login(token, username) {
    localStorage.setItem("jwt", token);
    setUser({ username });
  }

  function logout() {
    localStorage.removeItem("jwt");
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
    <AuthContext.Provider value={{ user, clientCredentialsToken, login, logout, refreshClientCredentialsToken }}>
      {children}
    </AuthContext.Provider>
  );
}

// Custom hook for convenience
export function useAuth() {
  return useContext(AuthContext);
}
