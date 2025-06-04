import { deleteReview, deleteUser, findMusicById, getAllMusic, getAllReviews, getAllUsers, getReviewById, getUserById, postReview, postUser, putReview, putUser } from "./backendApi";

export function testSuite() {

  
    // Find all reviews
    // getAllReviews()
    //     .then(data => {
    //         console.log("Get All Reviews Succeeded:")
    //         console.log(data);
    //     })
    //     .catch(reject => {
    //         console.log("Get All Reviews Failed:")
    //         console.log(reject);
    //     });


    // Find review by ID
    // getReviewById(1)
    //     .then(data => {
    //         console.log("Get Review By Id Succeeded:")
    //         console.log(data);
    //     })
    //     .catch(reject => {
    //         console.log("Get Review By Id Failed:")
    //         console.log(reject);
    //     });


    // Add review
    // const newReview = {
    //     userId: 1,
    //     musicId: 1,
    //     message: "Uhhh this is a good song I guess...",
    //     rating: 2,
    //     postedOn: "2025-06-03 07:14",
    //     tags: []
    // };
        
    // postReview(newReview)
    //     .then(data => {
    //         console.log("Post Review Succeeded:")
    //         console.log(data);
    //     })
    //     .catch(reject => {
    //         console.log("Post Review Failed:")
    //         console.log(reject);
    //     });


    // Edit Review
    const edittedReview = {
        reviewId: 1,
        userId: 1,
        musicId: 1,
        message: "Uhhh this is a good song I guess...",
        rating: 2,
        postedOn: "2025-06-03 07:14",
        tags: []

    }

    // putReview(edittedReview)
    //     .then(data => {
    //         console.log("Put Review Succeeded:")
    //         console.log(data);
    //     })
    //     .catch(reject => {
    //         console.log("Put Review Failed:")
    //         console.log(reject);
    //     })


    // Delete Review
    // NOTE: deletes review created by postReview() above
    // deleteReview(4)
    //     .then(data => {
    //         console.log("Delete Review Succeeded:")
    //         console.log(data);
    //     })
    //     .catch(reject => {
    //         console.log("Delete Review Failed:")
    //         console.log(reject);
    //     });


    // Find All Users
    // getAllUsers()
    //     .then(data => {
    //         console.log("Get All Users Succeeded:")
    //         console.log(data);
    //     })
    //     .catch(reject => {
    //         console.log("Get All Users Failed:")
    //         console.log(reject);
    //     })


    // Find User By Id
    // getUserById(1)
    //     .then(data => {
    //         console.log("Get User By ID Succeeded:")
    //         console.log(data);
    //     })
    //     .catch(reject => {
    //         console.log("Get User By ID Failed:")
    //         console.log(reject);
    //     })

    
    // Post User
    
    const newUser = {
        username: "natali",
        passwordHash: "as;dfjasdl;fja;sldfjk",
        email: "gorgeousgorgeousgirl@gmail.com"
    };

    // postUser(newUser)
    //     .then(data => {
    //         console.log("Post User Succeeded:")
    //         console.log(data);
    //     })
    //     .catch(reject => {
    //         console.log("Post User Failed:")
    //         console.log(reject);
    //     })


    // Edit User
    const edittedUser = {
        userId: 5,
        username: "natali_",
        passwordHash: "as;dfjasdl;fja;sldfjk",
        email: "gorgeousgorgeousgirl@gmail.com"
    };


    // putUser(edittedUser)
    //     .then(data => {
    //         console.log("Put User Succeeded:")
    //         console.log(data);
    //     })
    //     .catch(reject => {
    //         console.log("Put User Failed:")
    //         console.log(reject);
    //     })

    // Delete User
    // deleteUser(5)
    //     .then(data => {
    //         console.log("Delete User Succeeded:")
    //         console.log(data);
    //     })
    //     .catch(reject => {
    //         console.log("Delete User Failed:")
    //         console.log(reject);
    //     })


    // Find All Music
    getAllMusic()
        .then(data => {
            console.log("Find Music Succeeded:")
            console.log(data);
        })
        .catch(reject => {
            console.log("Find Music Failed:")
            console.log(reject);
        });

    // Find Music By ID
    // getMusicById(1)
    //     .then(data => {
    //         console.log("Find Music By ID Succeeded:")
    //         console.log(data);
    //     })
    //     .catch(reject => {
    //         console.log("Find Music By ID Failed:")
    //         console.log(reject);
    //     });
}