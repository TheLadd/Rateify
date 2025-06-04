// src/api/auth.js

const BASE_URL = "http://localhost:8080/api/auth";

export async function loginUser(username, password) {
  const response = await fetch(`${BASE_URL}/authenticate`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ username, password }),
  });

  if (!response.ok) throw new Error("Login failed");
  const data = await response.json();
  return data.jwt_token;
}

export async function registerUser(user) {
  const response = await fetch(`${BASE_URL}/register`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(user),
  });

  if (!response.ok) throw new Error("Registration failed");
  return await response.json();
}
