package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

public class Operator {

  protected String name;
  protected String id;
  protected String location;
  protected List<Activity> activities = new ArrayList<>();

  public Operator(String name, String id, String location) {
    this.name = name;
    this.id = id;
    this.location = location;
  }
}
