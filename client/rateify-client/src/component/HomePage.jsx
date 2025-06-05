import LoginForm from "./LoginForm";
import UserProfile from "./UserProfileForm";
import UserProfilePage from "./UserProfilePage";

export default function HomePage({ currentUser }) {
  return (
    <>
    
    <div className="text-center mt-5">
      <h1>Welcome to Rateify</h1>
      {currentUser && <p className="lead">Glad to see you, <strong>{currentUser}</strong>!</p>}
    </div>

    <section>
      <UserProfile />
      {/* <UserProfilePage /> */}
      {/* <LoginForm /> */}
    </section>
    </>
  );
}
