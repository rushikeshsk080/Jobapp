package com.SpringProject.firstjobapp.Review;

import com.SpringProject.firstjobapp.Company.Company;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ReviewService {


    public List<Review> getAllReviews(Long companyId);

    public boolean addReview(Review review ,Long companyId);

    public Review getReview(Long companyId, Long reviewId);

    public boolean updateReview(Long companyId, Long reviewId, Review review);

    public boolean deleteReview(Long companyId, Long reviewId);
}
