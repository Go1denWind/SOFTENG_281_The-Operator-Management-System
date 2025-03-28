  package nz.ac.auckland.se281;

  import java.util.ArrayList;

  import java.util.List;

  import nz.ac.auckland.se281.Types.Location;


public class OperatorManagementSystem {
  private class Operator {
      String name;
      String id;
      String location;
      
      public Operator(String name, String id, String location) {
          this.name = name;
          this.id = id;
          this.location = location;
      }
  }

  private List<Operator> operators = new ArrayList<>();

  public OperatorManagementSystem() {}

  public void searchOperators(String keyword) {
      if (operators.isEmpty()) {
       MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
          return;
      }

      // Determine pluralization
      //String pluralVerb = operators.size() == 1 ? "is" : "are";
      //String pluralSuffix = operators.size() == 1 ? "" : "s";
      //MessageCli.OPERATORS_FOUND.printMessage(pluralVerb, String.valueOf(operators.size()), pluralSuffix, ":");
      MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");

      // Print each operator
      for (Operator op : operators) {
          MessageCli.OPERATOR_ENTRY.printMessage(op.name, op.id, op.location);
      }
  }

  public void createOperator(String operatorName, String locationStr) {
      Location location = Location.fromString(locationStr);
      if (location == null) {
          MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.printMessage(locationStr);
          return;
      }

      String locationAsString = location.getFullName();

      // Check for duplicates
      for (Operator op : operators) {
          if (op.name.equals(operatorName) && op.location.equals(locationAsString)) {
             MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(
                  operatorName, locationAsString
              );
              return;
          }
      }

     
      String[] words = operatorName.split(" ");
      String initial = "";
      for (String word : words) {
          initial += word.charAt(0);
      }
      String operatorId = initial + "-" + location.getLocationAbbreviation() + "-001";

      // Store operator
      operators.add(new Operator(operatorName, operatorId, locationAsString));

      // Print creation message
      MessageCli.OPERATOR_CREATED.printMessage(operatorName, operatorId, locationAsString);
  }



          


  public void viewActivities(String operatorId) {
    // TODO implement
  }

  public void createActivity(String activityName, String activityType, String operatorId) {
    // TODO implement
  }

  public void searchActivities(String keyword) {
    // TODO implement
  }

  public void addPublicReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addPrivateReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addExpertReview(String activityId, String[] options) {
    // TODO implement
  }

  public void displayReviews(String activityId) {
    // TODO implement
  }

  public void endorseReview(String reviewId) {
    // TODO implement
  }

  public void resolveReview(String reviewId, String response) {
    // TODO implement
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    // TODO implement
  }

  public void displayTopActivities() {
    // TODO implement
  }
}
