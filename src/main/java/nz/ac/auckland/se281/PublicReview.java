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
      // If the review is anonymous, print "Anonymous" instead of the name
      MessageCli.REVIEW_ENTRY_HEADER.printMessage(
          String.valueOf(ratingInt), "5", "Public", fullReviewId, "Anonymous");
    } else {
      // If the review is not anonymous, print the name of the reviewer
      MessageCli.REVIEW_ENTRY_HEADER.printMessage(
          String.valueOf(ratingInt), "5", "Public", fullReviewId, name);
    }

    System.out.println("\"" + comment + "\"");

    if (isEndorsed) {
      MessageCli.REVIEW_ENTRY_ENDORSED.printMessage();
    }
  }
}
