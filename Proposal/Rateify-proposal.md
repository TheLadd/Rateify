# Rateify (Detailed)

## Problem Statement

Context:
In the digital age, music consumption is predominantly through streaming platforms, with Spotify leading the market. While Spotify offers extensive music libraries and personalized playlists, it lacks a feature for users to share reviews or ratings of tracks, albums, or artists. This absence limits the community's ability to engage in discussions or provide feedback on musical content.

Core Problem:
Music fans currently lack an integrated platform to share their opinions or explore others' perspectives on specific songs, artists, or albums. This gap limits the development of a community-driven space for music critique and discovery. A platform like Rateify addresses this by allowing anyone to sign up and leave reviews—no Spotify account required—while offering enhanced features for those who do connect their Spotify account.

Impact on Users:
- Lack of Feedback Mechanism: Users cannot share their thoughts or read reviews, leading to a passive listening experience.
- Discovery Challenges: Without community reviews, discovering new music based on peer opinions becomes difficult.
- Missed Engagement Opportunities: Artists and listeners miss out on valuable interactions that could enhance the music experience.

Opportunity for Solution
Introducing a platform like Rateify can fill this void by allowing users to search for any song/artist/album and leave a review—even without a Spotify account. Users with a connected Spotify account can unlock access to a broader library of songs/artists/albums to review. This feature fosters a sense of community, enhances music discovery through peer recommendations, and provides artists with valuable feedback directly from their listeners.

## Technical Solution

Overview of the Solution
Rateify is a web application that allows users to review and rate tracks, albums, and artists. Anyone can sign up and start leaving reviews, while users who connect their Spotify account gain access to enhanced features and a wider range of music. By leveraging Spotify URIs, Rateify ensures accurate identification and interaction with specific music content.

Key Features and Functionalities
User Authentication: Secure login and registration system with role-based access (User and Admin).

Review System: Users can write reviews and assign ratings to tracks, albums, and artists.

Content Browsing: Search and browse functionality for music content using music in a database or Spotify's API if they signed up with a spotify account.

Admin Dashboard: Admins can manage user content, moderate reviews, and handle reported issues.

User Profiles: Each user has a profile displaying their reviews, ratings, and activity.

Users will be able to follow eachother and see there reviews

### User Scenarios
- Music Enthusiast: John wants to share his thoughts on a new album he discovered. He logs into Rateify, searches for the album using its Spotify URI, writes a review, and rates it for his followers and others to see
- Curious Listener: Emily is looking for new music. She browses Rateify's top-rated tracks and reads user reviews to decide what to listen to next.
- Artist Feedback: An emerging artist, Alex, checks Rateify to read reviews and feedback on his latest release, helping him understand his audience better.

### Technology Stack
- Frontend: React.js for building a responsive and interactive user interface.
- Backend: Spring Boot with MVC architecture for handling business logic and API interactions.
- Database: MySQL for storing user data, reviews, ratings, and followers.
- Authentication: JWT (JSON Web Tokens) for secure user authentication and role management.
- Docker: implement docker to host our database.
- Spotify Integration: Utilizing Spotify's Web API to fetch music content and validate URIs.

## Glossary

Spotify URI: A unique identifier for Spotify content, such as tracks, albums, or artists (e.g., spotify:track:6rqhFgbbKwnb9MLmUQDhG6).

Review: User-generated content expressing opinions about a specific track, album, or artist.

Rating: A numerical value assigned by a user to indicate their evaluation of music content.

User: An individual who can browse, review, and rate music content on Rateify.

Admin: A user with elevated privileges to manage content, users, and oversee platform operations.

## High-level Requirements

User with a spotify account.

- Login/create an account to review music. Have the option to login with a spotify account.
- Add a rating/review for a song/artist/album
- Update a rating/review for a song/artist/album
- Remove a rating/review for a song/artist/album
- Display reviews for a given song/artist/album that has a review
- View other peoples profiles and there reviews/posts
- be able to like reviews/posts
- Add spotify Oauth to allow users to have a broader range of music/artists/albums to look through

Admin oversees users/reviews

- Delete a user
- Edit a user
- Delete a review
- Display users
- Display reviews

## User

### Data

- **SpotifyId**: The users spotify Id from spotifies api
- **Username**: The username of the user
- **Password**: The encrypted password for the user
- **IsAdmin**: determines if the user is an admin
- **SpotifyRefreshToken**: Used to get a fresh access token to use spotifys api

### Validation

- **SpotifyId**: is required cannot be blank
- **Username**: is required cannont be blank
- **Password**: is required cannot be blank
- **IsAdmin**: is required default set to false
- **SpotifyRefreshToken**: is required cannot be blank

## Review

### Data 

- **SpotifyURI**: Used to get the object from spotify
- **Message**: Message to leave the review
- **PostedOn**: Time and date the review was posted on

### Validation 

- **SpotifyURI**: is required cannot be blank
- **Message**: is required cannot be blank
- **PostedOn**: is required cannot be blank

## Audit

### Data

- **Action**: keeps track of what action was taken (Created, Edited, Deleted)
- **Message**: message to add for teh action taken

### Validation

- **Action**: is required cannot be blank
- **Message**: not required 
   
## User Stories

### Submit a Review

Goal: Allow users to write reviews for specific music content.

Implementation: Provide a form/search function where users can search for song/artist/album and retrieve the Spotify URI, write their review, and assign a rating.

Preconditions: User must be logged in.

Postconditions: Review is saved and associated with the specified music content.

### Edit a Review

Goal: Enable users to modify their existing reviews.

Implementation: Users can access their reviews and make edits as needed.

Preconditions: User must be logged in and the original author of the review.

Postconditions: Review is updated in the database.

### Delete a Review

Goal: Allow users to remove their reviews.

Implementation: Provide a delete option for each user review.

Preconditions: User must be logged in and the original author of the review.

Postconditions: Review is removed from the platform.

### Admin Moderation

Goal: Enable admins to manage and moderate user content.

Implementation: Admins can view all reviews, edit or delete inappropriate content, and manage user accounts.

Preconditions: User must be logged in with Admin role.

Postconditions: Content is moderated as per platform guidelines.

### Browse Reviews

Goal: Allow users to search and read reviews for specific music content.

Implementation: Implement search functionality using Spotify URIs or keywords.

Preconditions: None.

Postconditions: Relevant reviews are displayed to the user.

## Learning Goal

Objective: Integrate Spotify's Web API to fetch and validate music content using URIs. Also integrate jwt for security and user registration.

Application: Utilize the API to retrieve metadata for tracks, albums, and artists, ensuring accurate association with user reviews.

Resources: Study Spotify's official documentation, explore tutorials on API integration, and experiment with API endpoints.

Challenges: Handling API rate limits, ensuring data consistency, and managing authentication tokens.

Success Criteria: Successful retrieval and display of Spotify content metadata within the Rateify platform

### Front End Package/Class Overview

```
/src
├── api/                     -- All API calls to backend and Spotify
│   ├── spotifyApi.js        -- Spotify API wrappers (search, fetch URI data)
│   └── backendApi.js        -- Backend API wrappers (auth, users, reviews, etc.)
│
├── auth/                    -- Authentication logic
│   ├── AuthContext.jsx      -- React Context for auth state
│   ├── useAuth.js           -- Custom hook to access auth context
│   └── PrivateRoute.jsx     -- Wrapper for protected routes
│
├── components/              -- Reusable UI components
│   ├── ReviewCard.jsx
│   ├── ReviewForm.jsx
│   ├── MusicCard.jsx
│   ├── MoodTag.jsx
│   └── NavBar.jsx
│
├── pages/                   -- Route-based views
│   ├── HomePage.jsx
│   ├── LoginPage.jsx
│   ├── RegisterPage.jsx
│   ├── FeedPage.jsx
│   ├── ProfilePage.jsx
│   ├── ItemPage.jsx         -- Dynamic view for track/album/artist via URI
│   ├── AdminPage.jsx
│   └── NotFoundPage.jsx
│
├── styles/                  -- Global styles, bootstrap
│   └── index.css
│
├── utils/                   -- Utility functions
│   ├── spotifyUtils.js      -- Extract URI type, etc.
│   └── formatDate.js
│
├── App.jsx
└── main.jsx
```

### Back End Package/Class OverView
```
src/
├── main/
│   └── java/
│       └── com/
│           └── rateify/
│               ├── controller/
│               │   ├── UserController.java
│               │   └── ReviewController.java           
│               │   └── GlobalExceptionHandler.java     -- handles all exceptions
│               │
│               ├── domain/
│               │   ├── UserService.java                -- User validation/rules
│               │   └── ReviewService.java              -- Review validation/rules
│               │
│               ├── data/
│               │   ├── UserRepository.java             -- User interface
│               │   ├── ReviewRepository.java           -- Review interface
│               │   ├── FollowerRepository.java         -- Follwer interface
│               │   ├── LikeRepository.java             -- Like interface
│               │   └── AuditRepository.java            -- audit interface
│               │   ├── UserJdbcRepository.java         -- concrete repository
│               │   ├── ReviewJdbcRepository.java       -- concrete repository
│               │   ├── FollowerJdbcRepository.java     -- concrete repository
│               │   ├── LikeJdbcRepository.java         -- concrete repository
│               │   └── AuditJdbcRepository.java        -- concrete repository
│               │
│               ├── model/
│               │   ├── User.java                       -- User Model
│               │   ├── Review.java                     -- Review Model
│               │   └── Audit.java                      -- Audit Model
│               │   └── AuditAction.java                -- Enum for audit actions
│               │   └── Tags.java                       -- Enum for tags
│               │
│               └── App.java                            -- App entry point
│
└── test/
    └── java/
        └── com/
            └── rateify/
                ├── domain/
                │   ├── UserServiceTest.java            -- UserService tests
                │   └── ReviewServiceTest.java          -- ReviewService tests
                │
                └── data/
                   ├── UserJdbcRepositoryTest.java      -- UserJdbcRepository tests
                   ├── ReviewJdbcRepositoryTest.java    -- ReviewJdbcRepository tests
                   ├── FollowerJdbcRepositoryTest.java  -- FollowerJdbcRepository tests
                   ├── LikeJdbcRepositoryTest.java      -- LikeJdbcRepository tests
                   └── AuditJdbcRepositoryTest.java     -- AuditJdbcRepository tests
```


## Task list with estimated completetion times

### Phase 1: Database Design & Setup
- Design ERD & schema (2h)
- Set up MySQL database (1h)
- Create tables: User, Likes, Audit, Review, Follower, Tags (2h)
- Seed sample data (1h)
- Test relationships & indexing (1h)

### Phase 2: Backend (Spring Boot)
- Set up Spring Boot project with dependencies (1h)
- Configure database connection (1h)
- Create JPA Entities: User, Audit, Review (2h)
- Create Repositories for all entities (1.5h)
- Implement Services and business logic (3.5h)
- Build REST Controllers for API endpoints (3.5h)
- Request & store access token (2h)
- Write unit & integration tests (3.5h)
- Integrate Spotify OAuth: (3h)
- Fetch & map Spotify data (3.5h)

### Phase 3: Frontend (React + Bootstrap)
- Initialize React project with Bootstrap CSS (1h)
- Build register page (1h)
- Build login page (1h)
- Design & build dashboard (search, artist/album list) (3.5h)
- Create album details page (info + reviews) (3.5h)
- Implement review submission form + rating UI (2h)
- Build profile page (user reviews, favorites) (3.5h)
- Add review feed with filters/sorting (2h)
- Connect frontend to backend API (2h)
- Add validation & error handling (1.5h)
- Mobile responsiveness + UI polish (3.5h)
- Final frontend testing and bug fixes (2h)
