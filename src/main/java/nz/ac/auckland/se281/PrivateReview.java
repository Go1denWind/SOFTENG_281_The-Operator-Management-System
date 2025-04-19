package nz.ac.auckland.se281;

public class PrivateReview extends Review {
  private String name;
  private String email;
  private boolean needsFollowUp;
  private String response = "-";

  public PrivateReview(String fullReviewId,String id, String rating, String comment, String name, String email, boolean needsFollowUp) {
    super(fullReviewId, id, rating, comment);
    this.name = name;
    this.email = email;
    this.needsFollowUp = needsFollowUp;
    this.response = "-";
  }

  public void respond(String responseText) {
    response = responseText;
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
        String.valueOf(ratingInt), "5", "Private", fullReviewId, name);
         MessageCli.REVIEW_ENTRY_RESOLVED.printMessage(response);
    System.out.println("\"" + comment + "\"");
  }
}

