package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

public class ExpertReview extends Review {
  private String name;
  private boolean recommend;
  private List<String> images = new ArrayList<>();

  public ExpertReview(String id, String rating, String comment, String name, boolean recommend) {
    super(id, rating, comment);
    this.name = name;
    this.recommend = recommend;
  }

  public void addImage(String imageName) {
    images.add(imageName);
  }

  @Override
  public void print() {
    // logic to print expert review
  }
}