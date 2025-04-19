package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

public class Activity {
    public String name;
    public String type;
    public String id;
    public List<Review> reviews = new ArrayList<>();
    private int reviewCount = 0;

    public String getNextReviewId() {
        reviewCount++;
        return "R" + reviewCount;
    }

    public Activity(String name, String type, String id) {
        this.name = name;
        this.type = type;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public List<Review> getReviews() {
        return reviews;
    }

    // Method to calculate the average rating
    public int getAverageRating() {
        if (reviews.isEmpty()) {
            return 0; // No reviews, so return 0
        }

        int sum = 0;
        for (Review review : reviews) {
            sum += Integer.parseInt(review.getRating()); // Assuming Review class has a getRating method
        }

        return sum / reviews.size(); // Calculate and return the average
    }
}