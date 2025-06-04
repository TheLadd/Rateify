import React, { createContext, useState, useContext, useEffect } from "react";
import { jwtDecode } from "jwt-decode"; // fixed import

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null);

  // On mount, check for token and decode user
  useEffect(() => {
    const token = localStorage.getItem("jwt");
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
  function login(token) {
    localStorage.setItem("jwt", token);
    try {
      const decoded = jwtDecode(token);
      const user = {
        username: decoded.sub,
        roles: typeof decoded.authorities === "string"
          ? decoded.authorities.split(",")
          : decoded.authorities || [],
      };
      setUser(user);
    } catch (err) {
      console.error("Invalid token", err);
      setUser(null);
    }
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

export function useAuth() {
  return useContext(AuthContext);
}
