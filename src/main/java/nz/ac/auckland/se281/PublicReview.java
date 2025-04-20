package nz.ac.auckland.se281;

public class PublicReview extends Review {
  private String name;
  private boolean isAnonymous = false;
  private boolean isEndorsed = false;

  public PublicReview(
      String fullReviewId,
      String id,
      String rating,
      String comment,
      String name,
      boolean isAnonymous) {
    super(fullReviewId, id, rating, comment);
    this.name = name;
    this.isAnonymous = isAnonymous;
  }

  public void endorse() {
    MessageCli.REVIEW_ENDORSED.printMessage(fullReviewId);
    isEndorsed = true;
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

    if (isAnonymous) {
      MessageCli.REVIEW_ENTRY_HEADER.printMessage(
          String.valueOf(ratingInt), "5", "Public", fullReviewId, "Anonymous");
    } else {
      MessageCli.REVIEW_ENTRY_HEADER.printMessage(
          String.valueOf(ratingInt), "5", "Public", fullReviewId, name);
    }

    System.out.println("\"" + comment + "\"");

    if (isEndorsed) {
      MessageCli.REVIEW_ENTRY_ENDORSED.printMessage();
    }
  }
}

// Public Review are visible to everyone. They are added by customers who have experienced the
  // activity,reviewer’s name, rating, and comments.
  // Anonymous review wont print the name of the reviewer, but will print the rating and comments.
  // Admin can endorse the review, which will get marked when printed.
