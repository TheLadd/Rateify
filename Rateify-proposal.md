# Rateify (Detailed)

## High-level Requirements

User with a spotify account.

- Login/create an account linked to there spotify account
- Add a rating/review for a song/artist/album
- Update a rating/review for a song/artist/album
- Remove a rating/review for a song/artist/album
- Display reviews for a given song/artist/album that has a review
- View other peoples profiles and there reviews/posts
- be able to like reviews/posts

Admin oversees users/reviews

- Delete a user
- Edit a user
- Delete a review
- Edit a post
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

## Follower

### Data


## Technical Requirements

- Three layer architecture
- Data stored in mySql database
- Repositories should throw a custom data integration expection
- Repositoriy and service classes must be fully tested with postive and negative cases using a test file with test data.