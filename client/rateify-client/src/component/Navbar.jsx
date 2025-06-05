import { Link, NavLink, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

export default function Navbar() {
  const navigate = useNavigate();
  const { user, logout, userObject } = useAuth();

  const handleLogout = () => {
    logout();
    navigate("/");
  };

  const token = localStorage.getItem("jwt_token");
  const isAdmin = user?.roles?.includes("ROLE_ADMIN");
  const isSpotifyLinked = !!userObject?.spotifyUserId;

  const linkSpotify = () => {
    window.location.href = `http://localhost:8080/api/auth/spotify/login?token=${token}`;
  };

  return (
    <nav
      className="navbar navbar-expand-lg px-4 py-3"
      style={{
        backgroundColor: "#0f0f0f",
        borderBottom: "2px solid #00ff88",
        boxShadow: "0 4px 12px rgba(0,255,136,0.2)",
      }}
    >
      <div className="container-fluid">
        <Link
          className="navbar-brand"
          to="/"
          style={{
            color: "#00ff88",
            fontWeight: "bold",
            fontSize: "1.5rem",
            letterSpacing: "1px",
          }}
        >
          🎵 Rateify
        </Link>

        <div className="collapse navbar-collapse justify-content-end">
          <ul className="navbar-nav align-items-center gap-3">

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
                <li className="nav-item text-light">
                  Welcome, <strong style={{ color: "#00ff88" }}>{user.username}</strong>
                </li>

                <li className="nav-item">
                  <NavLink to="/" className="nav-link">
                    Home
                  </NavLink>
                </li>
                <li className="nav-item">
                  <NavLink to="/feed" className="nav-link">
                    Feed
                  </NavLink>
                </li>
                <li className="nav-item">
                  <NavLink to="/search" className="nav-link">
                    Search
                  </NavLink>
                </li>
                <li className="nav-item">
                  <NavLink to="/user" className="nav-link">
                    My Profile
                  </NavLink>
                </li>

                {isAdmin && (
                  <li className="nav-item">
                    <NavLink to="/admin" className="nav-link">
                      Admin
                    </NavLink>
                  </li>
                )}

                {!isSpotifyLinked ? (
                  <li className="nav-item">
                    <button
                      onClick={linkSpotify}
                      className="btn btn-outline-success btn-sm"
                      style={{ borderColor: "#00ff88", color: "#00ff88" }}
                      title="Connect your Spotify account"
                    >
                      <i className="fab fa-spotify me-2"></i>Link Spotify
                    </button>
                  </li>
                ) : (
                  <li className="nav-item text-success small" title="Spotify Linked">
                    <div
                      style={{ display: "flex", alignItems: "center", color: "#1DB954" }}
                    >
                      <svg width="20" height="20" fill="#1DB954" style={{ marginRight: 6 }} viewBox="0 0 24 24">
                        <path d="M12 0C5.4 0 0 5.4 0 12s5.4 12 12 12 12-5.4 12-12S18.66 0 12 0zm5.521 17.34c-.24.359-.66.48-1.021.24-2.82-1.74-6.36-2.101-10.561-1.141-.418.122-.779-.179-.899-.539-.12-.421.18-.78.54-.9 4.56-1.021 8.52-.6 11.64 1.32.42.18.479.659.301 1.02zm1.44-3.3c-.301.42-.841.6-1.262.3-3.239-1.98-8.159-2.58-11.939-1.38-.479.12-1.02-.12-1.14-.6-.12-.48.12-1.021.6-1.141C9.6 9.9 15 10.561 18.72 12.84c.361.181.54.78.241 1.2zm.12-3.36C15.24 8.4 8.82 8.16 5.16 9.301c-.6.179-1.2-.181-1.38-.721-.18-.601.18-1.2.72-1.381 4.26-1.26 11.28-1.02 15.721 1.621.539.3.719 1.02.419 1.56-.299.421-1.02.599-1.559.3z"/>
                      </svg>
                      <span>Connected</span>
                    </div>
                  </li>
                )}

                <li className="nav-item">
                  <NavLink to={`/user/${user?.userId}`} className="nav-link text-light">
                    <strong style={{ color: "#00ff88" }}>{`Profile`}</strong>
                  </NavLink>
                </li>

                <li className="nav-item">
                  <button
                    onClick={handleLogout}
                    className="btn btn-outline-danger btn-sm ml-2"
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
