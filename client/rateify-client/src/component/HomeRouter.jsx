import HomePage from "../pages/HomePage";       // non-logged-in homepage
import LoggedInHome from "../pages/LoggedInHome"; // logged-in homepage

function HomeRouter({ currentUser }) {
  if (currentUser) {
    return <LoggedInHome user={{ username: currentUser }} />;
  } else {
    return <HomePage />;
  }
}

export default HomeRouter;
