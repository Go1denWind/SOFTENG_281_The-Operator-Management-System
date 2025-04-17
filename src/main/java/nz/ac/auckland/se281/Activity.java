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


  public Activity (String name, String type, String id) {
    this.name = name;
    this.type = type;
    this.id = id;
  }
}