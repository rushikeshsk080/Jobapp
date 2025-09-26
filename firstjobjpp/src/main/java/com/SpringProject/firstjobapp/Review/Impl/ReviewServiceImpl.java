package com.SpringProject.firstjobapp.Review.Impl;

import com.SpringProject.firstjobapp.Company.Company;
import com.SpringProject.firstjobapp.Company.CompanyService;
import com.SpringProject.firstjobapp.Review.Review;
import com.SpringProject.firstjobapp.Review.ReviewRepository;
import com.SpringProject.firstjobapp.Review.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final CompanyService companyService;
    private final ReviewRepository reviewRepository;

    public ReviewServiceImpl(CompanyService companyService, ReviewRepository reviewRepository) {
        this.companyService = companyService;
        this.reviewRepository = reviewRepository;
    }


    @Override
    public List<Review> getAllReviews(Long companyId) {
        List<Review> reviews = reviewRepository.findByCompanyId(companyId);
        return reviews;
    }

    @Override
    public boolean addReview(Review review, Long companyId) {
        Company company = companyService.findCompanyById(companyId);
        if(company != null) {
            review.setCompany(company);
            reviewRepository.save(review);
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public Review getReview(Long companyId, Long reviewId) {
       List <Review> reviews= reviewRepository.findByCompanyId(companyId);
       return reviews.stream()
               .filter( review -> review.getId()
                       .equals(reviewId))
               .findFirst().orElse(null);

    }

    @Override
    public boolean updateReview(Long companyId, Long reviewId, Review updatedReview) {


        if(companyService.findCompanyById(companyId) != null){
            updatedReview.setCompany(companyService.findCompanyById(companyId));
            updatedReview.setId(reviewId);
            updatedReview.setDiscription(updatedReview.getDiscription());
            updatedReview.setRating(updatedReview.getRating());
            reviewRepository.save(updatedReview);
            return true;
        }
        return false;

    }

    @Override
    public boolean deleteReview(Long companyId, Long reviewId) {

       if(companyService.findCompanyById(companyId) != null && reviewRepository.existsById(reviewId) ) {

           Review review = reviewRepository.findById(reviewId).orElse(null);
           Company company = companyService.findCompanyById(companyId);
           company.getReviews().remove(review);
           review.setCompany(null);
           companyService.updateCompanybyId(companyId,company);
           reviewRepository.deleteById(reviewId);


           return true;

       }
       else {
           return false;
       }
    }


}
