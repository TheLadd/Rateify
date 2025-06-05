import { Link, NavLink, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

export default function Navbar() {
  const navigate = useNavigate();
  const { user, logout } = useAuth();

  function handleLogout() {
    logout(); // This already clears token and user
    navigate("/");
  }

  // Get token from localStorage for Spotify linking
  const token = localStorage.getItem("jwt_token");

  const linkSpotify = () => {
    window.location.href = `http://localhost:8080/api/auth/spotify/login?token=${token}`;
  };

  // Check if user has ROLE_ADMIN
  const isAdmin = user?.roles?.includes("ROLE_ADMIN");

  return (
    <nav className="navbar navbar-expand-lg navbar-light bg-light shadow-sm">
      <div className="container">
        <Link className="navbar-brand fw-bold" to="/">
          Rateify
        </Link>
        {/* <Link to={`/user/${currentUser.userId}`}>My profile</Link> */}
        <div className="collapse navbar-collapse" id="navbarNav">
          <ul className="navbar-nav ms-auto align-items-center">
            {!user ? (
              <>
                <li className="nav-item">
                  <NavLink to="/register" className="nav-link">
                    Register
                  </NavLink>
                </li>
                <li className="nav-item">
                  <NavLink to="/login" className="nav-link">
                    Login
                  </NavLink>
                </li>
              </>
            ) : (
              <>
                <li className="nav-item me-3">
                  <span className="navbar-text">
                    Welcome, <strong>{user.username}</strong>
                  </span>
                </li>

                {isAdmin && (
                  <li className="nav-item me-3">
                    <NavLink to="/admin" className="nav-link">
                      Admin
                    </NavLink>
                  </li>
                )}

                <li className="nav-item me-3">
                  <button onClick={linkSpotify} className="btn btn-success btn-sm">
                    Link Spotify Account
                  </button>
                </li>

                <li className="nav-item">
                  <button
                    onClick={handleLogout}
                    className="btn btn-outline-danger btn-sm"
                    style={{ marginLeft: "1rem" }}
                  >
                    Logout
                  </button>
                </li>
              </>
            )}
          </ul>
        </div>
      </div>
    </nav>
  );
}
