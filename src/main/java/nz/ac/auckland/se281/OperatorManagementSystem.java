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
  private int[] locationCounts = new int[Location.values().length];


  public OperatorManagementSystem() {}

  public void searchOperators(String keyword) {

    List<Operator> matchingOperators = new ArrayList<>();


     // Filter operators by keyword (location or name)
     
      if (keyword.equals("*")) {
        matchingOperators = new ArrayList<>(operators); // Copy all operators
    } else {
       for (Operator op : operators) {
        
            if (op.location.toLowerCase().contains(keyword.toLowerCase()) || 
                op.name.toLowerCase().contains(keyword.toLowerCase())) {
                matchingOperators.add(op);
            }
        }
    }
  

       if (matchingOperators.isEmpty()) {
        MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
           return;
       }
 
      
      String pluralVerb = matchingOperators.size() == 1 ? "is" : "are";
      String pluralSuffix = matchingOperators.size() == 1 ? "" : "s";
      MessageCli.OPERATORS_FOUND.printMessage(pluralVerb, String.valueOf(matchingOperators.size()), pluralSuffix, ":");

      // Print each operator
      for (Operator op : matchingOperators) {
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
      String locationAbbr = location.getLocationAbbreviation(); // Added this line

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
        // Get next sequence number for this location
        int count = locationCounts[location.ordinal()] + 1;
        locationCounts[location.ordinal()] = count;
        
        // Format with leading zeros (001, 002, etc.)
        String sequence = String.format("%03d", count);
        String operatorId = initial.toUpperCase() + "-" + locationAbbr + "-" + sequence;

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


