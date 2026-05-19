package org.example.uberreviewservice.services;

import org.example.uberreviewservice.models.Review;
import org.example.uberreviewservice.repositories.ReviewRepositories;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;



@Service
public class ReviewServices implements CommandLineRunner {
    private final ReviewRepositories reviewRepositories;

    public ReviewServices(ReviewRepositories reviewRepositories) {
        this.reviewRepositories = reviewRepositories;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Review Service is running...");
        Review r =Review.builder()
                .content("Great ride, very comfortable!")
                .rating(4.5)
                .build();
        reviewRepositories.save(r);
        System.out.println("Review Service has been saved successfully..."+r);
    }
}
