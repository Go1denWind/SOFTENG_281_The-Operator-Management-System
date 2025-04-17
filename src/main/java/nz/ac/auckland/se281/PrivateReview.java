package nz.ac.auckland.se281;

public class PrivateReview extends Review {
  private String name;
  private String email;
  private boolean needsFollowUp;
  private String response = "-";

  public PrivateReview(String id, String rating, String comment, String name, String email, boolean needsFollowUp) {
    super(id, rating, comment);
    this.name = name;
    this.email = email;
    this.needsFollowUp = needsFollowUp;
  }

  public void respond(String responseText) {
    response = responseText;
  }

  @Override
  public void print() {
    // logic to print private review
  }
}

