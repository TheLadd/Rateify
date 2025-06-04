import React, { createContext, useState, useContext } from "react";

// Create the context
const AuthContext = createContext(null);

// Provider component to wrap your app
export function AuthProvider({ children }) {
  const [user, setUser] = useState(null); // store user info here

  function login(token, username) {
    localStorage.setItem("jwt", token);
    setUser({ username });
  }

  function logout() {
    localStorage.removeItem("jwt");
    setUser(null);
  }

  return (
    <AuthContext.Provider value={{ user, login, logout }}>
      {children}
    </AuthContext.Provider>
  );
}

// Custom hook for convenience
export function useAuth() {
  return useContext(AuthContext);
}
