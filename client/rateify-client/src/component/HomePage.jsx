import LoginForm from "./LoginForm";
import UserProfile from "./UserProfileForm";
import UserProfilePage from "./UserProfilePage";

export default function HomePage({ currentUser }) {
import { useAuth } from "../context/AuthContext"

export default function HomePage() {
  const { user, userObject } = useAuth();

  return (
    <>

    <div className="text-center mt-5">
      <h1>Welcome to Rateify</h1>
      {user?.username && <p className="lead">Glad to see you, <strong>{user.username}</strong>!</p>}
    </div>

    <section>
      <UserProfile />
      {/* <UserProfilePage /> */}
      {/* <LoginForm /> */}
    </section>
    </>
  );
}
