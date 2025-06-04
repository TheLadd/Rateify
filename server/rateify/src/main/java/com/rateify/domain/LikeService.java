package com.rateify.domain;

import com.rateify.data.LikeRepository;
import com.rateify.model.Like;
import org.springframework.stereotype.Service;

@Service
public class LikeService {

    private final LikeRepository likeRepository;
    final ValidationService<Like> validator = new ValidationService<>();

    public LikeService(LikeRepository likeRepository) {
        this.likeRepository = likeRepository;
    }

    public Result<Like> add(Like like) {
        Result<Like> result = new Result<>();

        validator.validate(like, result);
        if (!result.isSuccess()) return result;

        result.setPayload(like);
        return result;
    }

    public boolean deleteLike(Like like) {
        return likeRepository.deleteByUserAndReviewId(like.getUserId(), like.getReviewId());
    }
}
