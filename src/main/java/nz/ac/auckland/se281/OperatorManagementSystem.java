package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

import nz.ac.auckland.se281.Types.ActivityType;
import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  private List<Operator> operators = new ArrayList<>();

  // Array to track the number of operators per location
  private int[] locationCounts = new int[Location.values().length];

  public OperatorManagementSystem() {}

  public void searchOperators(String keyword) {

    List<Operator> matchingOperators = new ArrayList<>();

    if (keyword.equals("*")) {
      matchingOperators = new ArrayList<>(operators);
    } else {

      String normalizedKeyword = keyword.trim().toLowerCase();
      for (Operator op : operators) {
        if (op.location.toLowerCase().contains(normalizedKeyword)
            || op.name.toLowerCase().contains(normalizedKeyword)
            || op.id.toLowerCase().contains(normalizedKeyword)) {
          matchingOperators.add(op);
        }
      }
    }

    if (matchingOperators.isEmpty()) {
      MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
      return;
    }

    // Change the output print format by plurality
    String pluralVerb = matchingOperators.size() == 1 ? "is" : "are";
    String pluralSuffix = matchingOperators.size() == 1 ? "" : "s";
    MessageCli.OPERATORS_FOUND.printMessage(
        pluralVerb, String.valueOf(matchingOperators.size()), pluralSuffix, ":");

    // Print each operator
    for (Operator op : matchingOperators) {
      MessageCli.OPERATOR_ENTRY.printMessage(op.name, op.id, op.location);
    }
  }

  public void createOperator(String operatorName, String locationStr) {

    if (operatorName.length() < 3) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.printMessage(operatorName);
      return;
    }

    Location location = Location.fromString(locationStr);
    if (location == null) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.printMessage(locationStr);
      return;
    }

    String locationAsString = location.getFullName();
    String locationAbbr = location.getLocationAbbreviation();
    // Check for duplicates
    for (Operator op : operators) {
      if (op.name.equals(operatorName) && op.location.equals(locationAsString)) {
        MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(
            operatorName, locationAsString);
        return;
      }
    }

    String[] words = operatorName.split(" ");
    String initial = "";
    for (String word : words) {
      initial += word.charAt(0);
    }

    int count = locationCounts[location.ordinal()] + 1;
    locationCounts[location.ordinal()] = count;

    String sequence = String.format("%03d", count);
    String operatorId = initial.toUpperCase() + "-" + locationAbbr + "-" + sequence;

    operators.add(new Operator(operatorName, operatorId, locationAsString));

    // Print creation message
    MessageCli.OPERATOR_CREATED.printMessage(operatorName, operatorId, locationAsString);
  }

  public void viewActivities(String operatorId) {
    String searchId = operatorId.toLowerCase(); // Convert once for consistency

    for (Operator op : operators) {
      if (op.id.toLowerCase().equals(searchId)) { 
        List <Activity> activities = op.activities;
        if (activities.isEmpty()) {
          MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
          return;
        }
    

    String verb = activities.size() == 1 ? "is" : "are";
    String suffix = activities.size() == 1 ? "y" : "ies";
    
    MessageCli.ACTIVITIES_FOUND.printMessage(verb, String.valueOf(activities.size()), suffix, ":");

        for (Activity act : activities) {
          MessageCli.ACTIVITY_ENTRY.printMessage(act.name, act.id, act.type, op.name);
        }
        return;
      }
    }
    MessageCli.OPERATOR_NOT_FOUND.printMessage(operatorId);
  }

  public void createActivity(String activityName, String activityType, String operatorId) {

    if (activityName.length() < 3) {
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_ACTIVITY_NAME.printMessage(activityName);
      return;
    }
    Operator targetOperator = null;
    for (Operator op : operators) {
      if (op.id.equals(operatorId)) {
        targetOperator = op;
        break;
      }
    }
    if (targetOperator == null) {
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_OPERATOR_ID.printMessage(operatorId);
      return;
    }
    int activityCount = targetOperator.activities.size() + 1;
    String sequence = String.format("%03d", activityCount);
    String activityId = operatorId + "-" + sequence;


for (Activity act : targetOperator.activities) {
  if (act.name.equalsIgnoreCase(activityName)) {
    MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(activityName, operatorId);
    return;
  }
}

    Activity newActivity = new Activity(activityName, activityType, activityId);
    targetOperator.activities.add(newActivity);

    MessageCli.ACTIVITY_CREATED.printMessage(
        activityName, activityId, activityType, targetOperator.name);
  }


    public void searchActivities(String keyword) {
      List<Activity> matching = new ArrayList<>();
    
      String kw = keyword.toLowerCase();
    
      for (Operator op : operators) {
        for (Activity act : op.activities) {
          boolean match = false;
    
          if (keyword.equals("*")) {
            match = true;
          } else {
            if (act.name.toLowerCase().contains(kw)) {
              match = true;
            }
    
            else if (act.type.toString().toLowerCase().contains(kw)) {
              match = true;
            }
    
            // Check if keyword appears in any form of the operator location
            else if (op.location.toLowerCase().contains(kw)
                || op.location.toLowerCase().contains(kw)
                || op.location.toLowerCase().contains(kw)) {
              match = true;
            }
          }
    
          if (match) {
            matching.add(act);
          }
        }
      }
    
      if (matching.isEmpty()) {
        MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
        return;
      }
    
      // Handle correct wording for singular/plural result
      String verb = matching.size() == 1 ? "is" : "are";
      String suffix = matching.size() == 1 ? "y" : "ies";
      String count = String.valueOf(matching.size());
    
      MessageCli.ACTIVITIES_FOUND.printMessage(verb, count, suffix, ":");
    
      // for (Activity a : matching) {
      //   Operator op = findOperatorById(Activity.getOperatorIdFromActivityId(a.id));
      //   MessageCli.ACTIVITY_ENTRY.printMessage(a.name, a.id, a.type.toString(), op.name);
      // }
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
