import { deleteReview, getAllReviews, getAllUsers, getReviewById, postReview, putReview } from "./backendApi";

export function testSuite() {

  
    // Find all reviews
    getAllReviews()
        .then(data => {
            console.log("Get All Reviews Succeeded:")
            console.log(data);
        })
        .catch(reject => {
            console.log("Get All Reviews Failed:")
            console.log(reject);
        });


    // Find review by ID
    getReviewById(1)
        .then(data => {
            console.log("Get Review By Id Succeeded:")
            console.log(data);
        })
        .catch(reject => {
            console.log("Get Review By Id Failed:")
            console.log(reject);
        });


    // Add review
    const newReview = {
        userId: 1,
        musicId: 1,
        message: "Uhhh this is a good song I guess...",
        rating: 2,
        postedOn: "2025-06-03 07:14",
        tags: []
    };
        
    postReview(newReview)
        .then(data => {
            console.log("Post Review Succeeded:")
            console.log(data);
        })
        .catch(reject => {
            console.log("Post Review Failed:")
            console.log(reject);
        });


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

    putReview(edittedReview)
        .then(data => {
            console.log("Put Review Succeeded:")
            console.log(data);
        })
        .catch(reject => {
            console.log("Put Review Failed:")
            console.log(reject);
        })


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
    getAllUsers()
        .then(data => {
            console.log("Get All Users Succeeded:")
            console.log(data);
        })
        .catch(reject => {
            console.log("Get All Users Failed:")
            console.log(reject);
        })
}