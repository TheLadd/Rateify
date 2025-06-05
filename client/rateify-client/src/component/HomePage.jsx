import { useAuth } from "../context/AuthContext"

export default function HomePage() {
  const { user, userObject } = useAuth();
  
  return (
    <div className="text-center mt-5">
      <h1>Welcome to Rateify</h1>
      {user?.username && <p className="lead">Glad to see you, <strong>{user.username}</strong>!</p>}
    </div>
  );
}
