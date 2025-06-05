import { BrowserRouter as Router, Routes, Route, Navigate } from "react-router-dom";
import { useEffect, useState } from "react";
import Navbar from "./component/Navbar";
import LoginForm from "./component/LoginForm";
import HomePage from "./component/HomePage";
import RegisterForm from "./component/RegisterForm";
import Feed from "./component/Feed";
// import { testSuite } from "./api/backendApiTest";
import {getClientCredentialsToken, searchForMusic} from "./api/spotifyApi";
import Search from "./component/Search";
import UserProfile from "./component/UserProfileForm";
import UserProfilePage from "./component/UserProfilePage";
import UserProfileForm from "./component/UserProfileForm";

export default function App() {
  const [jwt, setJwt] = useState(localStorage.getItem("jwt"));
  const [currentUser, setCurrentUser] = useState(null);

  // Decode user info from JWT
  useEffect(() => {
    if (jwt) {
      try {
        const payload = JSON.parse(atob(jwt.split('.')[1]));
        setCurrentUser(payload.sub || payload.username || null);
      } catch {
        setCurrentUser(null);
      }
    } else {
      setCurrentUser(null);
    }
  }, [jwt]);

  function handleLogin(token) {
    localStorage.setItem("jwt", token);
    setJwt(token);
  }

  function handleLogout() {
    localStorage.removeItem("jwt");
    setJwt(null);
  }

  return (
    <Router>
      <Navbar currentUser={currentUser} onLogout={handleLogout} />
      <div className="container mt-4">
        <Routes>
          <Route path="/" element={<HomePage currentUser={currentUser} />} />
          <Route path="/login" element={<LoginForm onLogin={handleLogin} />} />
          <Route path="/register" element={<RegisterForm />} />
          <Route path="/feed" element={<Feed />} />
          <Route path="/search" element={<Search />} />
          <Route path="*" element={<Navigate to="/" />} />
          <Route path="/user/edit/:id" element={<UserProfileForm />} />
          <Route path="/user/:id" element={<UserProfilePage />} />
        </Routes>
      </div>
    </Router>
  );
}
