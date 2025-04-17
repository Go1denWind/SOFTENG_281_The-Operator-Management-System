package nz.ac.auckland.se281;

public class PublicReview extends Review {
  private String name;
  private boolean isAnonymous;
  private boolean isEndorsed = false;

  public PublicReview(String id, String rating, String comment, String name, boolean isAnonymous) {
    super(id, rating, comment);
    this.name = name;
    this.isAnonymous = isAnonymous;
  }

  public void endorse() {
    isEndorsed = true;
  }

  @Override
  public void print() {
    // logic to print public review
  }
}