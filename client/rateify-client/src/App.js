import { BrowserRouter as Router, Routes, Route, Navigate } from "react-router-dom";
import { useEffect, useState } from "react";
import { useAuth } from "./context/AuthContext";
import Navbar from "./component/Navbar";
import LoginForm from "./component/LoginForm";
import HomePage from "./component/HomePage";
import RegisterForm from "./component/RegisterForm";
import AdminPage from "./component/AdminPage";
import AccessDenied from "./component/AccessDenied";
import RequireAdmin from "./component/RequireAdmin";
import LoginSuccess from "./component/LoginSuccess";
import Feed from "./component/Feed";
// import { testSuite } from "./api/backendApiTest";
import {getClientCredentialsToken, searchForMusic} from "./api/spotifyApi";
import Search from "./component/Search";
import ReviewSubmission from "./component/ReviewSubmission";
import { testSuite } from "./api/backendApiTest";
import UserProfile from "./component/UserProfileForm";
import UserProfilePage from "./component/UserProfilePage";
import UserProfileForm from "./component/UserProfileForm";
import HomeRouter from "./component/HomeRouter";


export default function App() {
  const { user, onLogin, logout } = useAuth();
  const currentUser = user;

  return (
    <Router>
      <Navbar currentUser={user?.username} onLogout={logout} />
      <div className="container mt-4">
        <Routes>
          <Route path="/user" element={<UserProfilePage />} />
          <Route path="/" element={<HomeRouter currentUser={user?.username} />} />
          <Route path="/login" element={<LoginForm onLogin={onLogin} />} />
          <Route path="/register" element={<RegisterForm />} />
          <Route path="/login-success" element={<LoginSuccess />} />
          <Route path="/access-denied" element={<AccessDenied />} />
          <Route path="/feed" element={<Feed />} />
          <Route path="/search" element={<Search />} />
          <Route path="/review/form" element={<ReviewSubmission currentUser={currentUser} />} />
          <Route path="/review/form/:reviewId" element={<ReviewSubmission currentUser={currentUser} />} />
          <Route path="*" element={<Navigate to="/" />} />
          <Route
            path="/admin"
            element={
              <RequireAdmin>
                <AdminPage />
              </RequireAdmin>
            }
          />
          <Route path="/user/edit/:id" element={<UserProfileForm />} />
          <Route path="/user/:id" element={<UserProfilePage />} />
        </Routes>
      </div>
    </Router>
  );
}
