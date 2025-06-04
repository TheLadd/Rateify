import { Link, NavLink, useNavigate } from "react-router-dom";

export default function Navbar({ currentUser, onLogout }) {
  const navigate = useNavigate();

  function handleLogout() {
    onLogout();
    navigate("/");
  }

  // Stub for now — replace with your Spotify OAuth flow handler
  function handleLinkSpotify() {
    // For now just navigate to /link-spotify or start OAuth here
    navigate("/link-spotify");
  }

  return (
    <nav className="navbar navbar-expand-lg navbar-light bg-light shadow-sm">
      <div className="container">
        <Link className="navbar-brand fw-bold" to="/">
          Rateify
        </Link>
        <div className="collapse navbar-collapse" id="navbarNav">
          <ul className="navbar-nav ms-auto align-items-center">
            {!currentUser ? (
              <>
                <li className="nav-item">
                  <NavLink to="/register" className="nav-link">Register</NavLink>
                </li>
                <li className="nav-item">
                  <NavLink to="/login" className="nav-link">Login</NavLink>
                </li>
              </>
            ) : (
              <>
                <li className="nav-item me-3">
                  <span className="navbar-text">
                    Welcome, <strong>{currentUser}</strong>
                  </span>
                </li>

                {/* Spotify link button */}
                <li className="nav-item me-3">
                  <button
                    onClick={handleLinkSpotify}
                    className="btn btn-success btn-sm"
                  >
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
