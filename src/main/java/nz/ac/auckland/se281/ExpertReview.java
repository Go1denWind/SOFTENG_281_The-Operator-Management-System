package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

public class ExpertReview extends Review {
  private String name;
  private boolean recommend;
  private List<String> images = new ArrayList<>();

  public ExpertReview(
      String fullReviewId,
      String id,
      String rating,
      String comment,
      String name,
      boolean recommend) {
    super(fullReviewId, id, rating, comment);
    this.name = name;
    this.recommend = recommend;
  }

  public void addImage(String imageName) {
    images.add(imageName);
  }

  public List<String> getImages() {
    return images;
  }

  public String getRating() {
    return rating;
  }

  @Override
  public void print() {
    int ratingInt = Integer.parseInt(rating);
    if (ratingInt < 1) {
      ratingInt = 1;
    } else if (ratingInt > 5) {
      ratingInt = 5;
    }

    MessageCli.REVIEW_ENTRY_HEADER.printMessage(
        String.valueOf(ratingInt), "5", "Expert", fullReviewId, name);
    System.out.println("\"" + comment + "\"");

    // ✅ Always print recommendation status if recommend == true
    if (recommend) {
      MessageCli.REVIEW_ENTRY_RECOMMENDED.printMessage();
    }

    // ✅ Only print images if they exist
    if (!images.isEmpty()) {
      MessageCli.REVIEW_ENTRY_IMAGES.printMessage(String.join(",", images));
    }
  }
}
