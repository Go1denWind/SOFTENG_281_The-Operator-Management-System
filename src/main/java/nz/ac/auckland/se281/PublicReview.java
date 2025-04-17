package nz.ac.auckland.se281;

public class PublicReview extends Review {
  private String name;
  private boolean isAnonymous;
  private boolean isEndorsed = false;

  public PublicReview(String fullReviewId,String id, String rating, String comment, String name, boolean isAnonymous) {
    super(fullReviewId,id, rating, comment);
    this.name = name;
    this.isAnonymous = isAnonymous;
  }

  public void endorse() {
    isEndorsed = true;
  }

  @Override
public void print() {
    MessageCli.REVIEW_ENTRY_HEADER.printMessage(
        String.valueOf(rating), "5", "Public", fullReviewId, name);
    System.out.println("\"" + comment + "\"");
}
}


//Public Review are visible to everyone. They are added by customers who have experienced the
  // activity,reviewer’s name, rating, and comments.
  // Anonymous review wont print the name of the reviewer, but will print the rating and comments.
  // Admin can endorse the review, which will get marked when printed.
