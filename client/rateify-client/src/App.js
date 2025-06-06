import { BrowserRouter as Router, Routes, Route, Navigate } from "react-router-dom";
import { useAuth } from "./context/AuthContext";
import Navbar from "./component/Navbar";
import LoginForm from "./component/LoginForm";
import RegisterForm from "./component/RegisterForm";
import AdminPage from "./pages/AdminPage";
import AccessDenied from "./pages/AccessDenied";
import RequireAdmin from "./component/RequireAdmin";
import LoginSuccess from "./component/LoginSuccess";
import Feed from "./component/Feed";
import Search from "./pages/Search";
import ReviewSubmission from "./component/ReviewSubmission";
import UserProfilePage from "./pages/UserProfilePage";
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
