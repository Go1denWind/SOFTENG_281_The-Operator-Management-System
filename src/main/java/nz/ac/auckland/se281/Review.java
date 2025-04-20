package nz.ac.auckland.se281;

public abstract class Review {
  protected String fullReviewId;
  protected String id;
  protected String rating;
  protected String comment;

  public Review(String fullReviewId, String id, String rating, String comment) {
    this.id = id;
    this.rating = rating;
    this.comment = comment;
    this.fullReviewId = fullReviewId;
  }

  public String getId() {
    return id;
  }

  public String getRating() {
    return rating;
  }

  public abstract void print(); // Implement in each subclass
}
