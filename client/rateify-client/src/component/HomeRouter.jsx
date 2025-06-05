import HomePage from "./HomePage";       // non-logged-in homepage
import LoggedInHome from "./LoggedInHome"; // logged-in homepage

function HomeRouter({ currentUser }) {
  if (currentUser) {
    return <LoggedInHome user={{ username: currentUser }} />;
  } else {
    return <HomePage />;
  }
}

export default HomeRouter;
