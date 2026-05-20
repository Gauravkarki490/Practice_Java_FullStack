package org.example.uberreviewservice.services;

import org.example.uberreviewservice.models.Booking;
import org.example.uberreviewservice.models.Review;
import org.example.uberreviewservice.repositories.BookingRepository;
import org.example.uberreviewservice.repositories.ReviewRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;


@Service
public class ReviewServices implements CommandLineRunner {
    private final ReviewRepository reviewRepository;
    private final BookingRepository bookingRepository;

    public ReviewServices(ReviewRepository reviewRepository, BookingRepository bookingRepository) {
        this.reviewRepository = reviewRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Review Service is running...");
//        Review r =Review.builder()
//                .content("Great ride, very comfortable!")
//                .rating(4.5)
//                .build();
//        Booking b = Booking.builder()
//                    .driverReview(r)
//                    .endTime(new Date())
//                    .build();
//        bookingRepository.save(b);
//        reviewRepository.save(r);

//        System.out.println("Review Service has been saved successfully..."+r);
        Optional<Booking> booking = bookingRepository.findById(UUID.fromString("9cbb9104-d446-4aca-a873-1dd2378a1150"));
        if(booking.isPresent()){
            System.out.println("Booking found: " + booking.get());
            bookingRepository.delete(booking.get());
        } else {
            System.out.println("Booking not found.");
        }
    }
}
