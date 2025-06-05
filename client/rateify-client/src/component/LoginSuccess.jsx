import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

function LoginSuccess() {
  const navigate = useNavigate();
  const [token, setToken] = useState(null);

  useEffect(() => {
    const params = new URLSearchParams(window.location.search);
    const jwtToken = params.get("jwt_token");
    if (jwtToken) {
      setToken(jwtToken);
      localStorage.setItem("jwt_token", jwtToken);
    }
  }, []);

  useEffect(() => {
    if (token) {
      navigate("/");
    }
  }, [token, navigate]);

  return <div>Logging you in with Spotify...</div>;
}

export default LoginSuccess;
