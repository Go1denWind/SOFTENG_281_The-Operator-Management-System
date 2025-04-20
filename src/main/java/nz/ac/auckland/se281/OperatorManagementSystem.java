package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;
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
    String searchId = operatorId.toLowerCase();

    for (Operator op : operators) {
      if (op.id.toLowerCase().equals(searchId)) {
        // Store the operator's activities
        List<Activity> activities = op.activities;
        if (activities.isEmpty()) {
          MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
          return;
        }

        String verb = activities.size() == 1 ? "is" : "are";
        String suffix = activities.size() == 1 ? "y" : "ies";
        // Retutn the String representation of the size of the activities.
        MessageCli.ACTIVITIES_FOUND.printMessage(
            verb, String.valueOf(activities.size()), suffix, ":");

        for (Activity act : activities) {
          MessageCli.ACTIVITY_ENTRY.printMessage(act.name, act.id, act.type, op.name);
        }
        return;
      }
    }
    MessageCli.OPERATOR_NOT_FOUND.printMessage(operatorId);
  }

  public void createActivity(String activityName, String activityType, String operatorId) {
    activityName = activityName.trim();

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

    // ✅ Move this logic here
    Types.ActivityType activityTypeEnum = Types.ActivityType.fromString(activityType.trim());

    activityType = activityTypeEnum.toString(); // This sets it to capitalized e.g. "Adventure"
    int activityCount = targetOperator.activities.size() + 1;
    String sequence = String.format("%03d", activityCount);
    String activityId = operatorId + "-" + sequence;

    for (Activity act : targetOperator.activities) {
      if (act.name.equalsIgnoreCase(activityName)) {
        MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(
            activityName, operatorId);
        return;
      }
    }

    Activity newActivity = new Activity(activityName, activityType, activityId);
    targetOperator.activities.add(newActivity);

    MessageCli.ACTIVITY_CREATED.printMessage(
        activityName, activityId, activityType, targetOperator.name);
  }

  public void searchActivities(String keyword) {

    keyword = keyword.trim();
    List<Activity> matchingActivities = new ArrayList<>();
    String normalizedKeyword = keyword.toLowerCase();

    for (Operator op : operators) {
      // Convert stored location string to Location enum
      Location location = null;
      for (Location loc : Location.values()) {
        if (loc.getFullName().equalsIgnoreCase(op.location)
            || loc.getNameEnglish().equalsIgnoreCase(op.location)
            || loc.getNameTeReo().equalsIgnoreCase(op.location)) {
          location = loc;
          break;
        }
      }

      for (Activity act : op.activities) {
        boolean matches = false;

        if (keyword.equals("*")) {
          matches = true;
        } else {
          // Check activity name
          if (act.name.toLowerCase().contains(normalizedKeyword)) {
            matches = true;
          }
          // Check activity type
          else if (act.type.toLowerCase().contains(normalizedKeyword)) {
            matches = true;
          }
          // Check location information
          else if (location != null) {
            if (location.getNameEnglish().toLowerCase().contains(normalizedKeyword)
                || location.getNameTeReo().toLowerCase().contains(normalizedKeyword)
                || location.getLocationAbbreviation().toLowerCase().contains(normalizedKeyword)) {
              matches = true;
            }
          }
        }

        if (matches) {
          matchingActivities.add(act);
        }
      }
    }

    // Rest of the method (output formatting) remains the same...
    if (matchingActivities.isEmpty()) {
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
      return;
    }

    String verb = matchingActivities.size() == 1 ? "is" : "are";
    String suffix = matchingActivities.size() == 1 ? "y" : "ies";
    String count = String.valueOf(matchingActivities.size());

    MessageCli.ACTIVITIES_FOUND.printMessage(verb, count, suffix, ":");
    // by using the findOperatorForActivity method, we can find the operator for each activity and
    // print it out.
    for (Activity act : matchingActivities) {
      Operator op = findOperatorForActivity(act);
      if (op != null) {
        MessageCli.ACTIVITY_ENTRY.printMessage(act.name, act.id, act.type, op.name);
      }
    }
  }

  private Operator findOperatorForActivity(Activity activity) {
    for (Operator op : operators) {
      if (op.activities.contains(activity)) {
        return op;
      }
    }
    return null;
  }

  public void addPublicReview(String activityId, String[] options) {

    for (Operator op : operators) {
      for (Activity act : op.activities) {
        if (act.id.equals(activityId)) {
          String reviewerName = options[0];
          boolean isAnonymous = options[1].equalsIgnoreCase("y");
          String rating = options[2];
          String comment = options[3];

          String reviewId = act.getNextReviewId();
          String fullReviewId = activityId + "-" + reviewId;

          PublicReview review =
              new PublicReview(fullReviewId, reviewId, rating, comment, reviewerName, isAnonymous);
          act.reviews.add(review);

          MessageCli.REVIEW_ADDED.printMessage("Public", fullReviewId, act.name);

          return;
        }
      }
    }

    // Only print this once after checking all activities
    MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
  }

  public void addPrivateReview(String activityId, String[] options) {
    for (Operator op : operators) {
      for (Activity act : op.activities) {
        if (act.id.equals(activityId)) {
          String name = options[0];
          String email = options[1];
          String rating = options[2];
          String comment = options[3];
          boolean needsFollowUp = options[4].equalsIgnoreCase("y");

          String reviewId = act.getNextReviewId();
          String fullReviewId = activityId + "-" + reviewId;

          // Add the review to the activity's reviews list
          PrivateReview review =
              new PrivateReview(
                  fullReviewId, reviewId, rating, comment, name, email, needsFollowUp);
          act.reviews.add(review);

          MessageCli.REVIEW_ADDED.printMessage("Private", fullReviewId, act.name);
          return;
        }
      }
    }

    MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
  }

  public void addExpertReview(String activityId, String[] options) {
    for (Operator op : operators) {
      for (Activity act : op.activities) {
        if (act.id.equals(activityId)) {
          String name = options[0];
          String rating = options[1];
          String comment = options[2];
          // Check if the user recommends the activity
          // If the user enters "y" or "Y", set recommends to true, otherwise false
          boolean recommends = options[3].equalsIgnoreCase("y");

          String reviewId = act.getNextReviewId();
          String fullReviewId = activityId + "-" + reviewId;

          ExpertReview review =
              new ExpertReview(fullReviewId, reviewId, rating, comment, name, recommends);
          act.reviews.add(review);

          MessageCli.REVIEW_ADDED.printMessage("Expert", fullReviewId, act.name);
          return;
        }
      }
    }

    MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
  }

  public void displayReviews(String activityId) {
    for (Operator op : operators) {
      for (Activity act : op.activities) {
        if (act.id.equals(activityId)) {
          List<Review> reviews = act.reviews;

          if (reviews.isEmpty()) {
            MessageCli.REVIEWS_FOUND.printMessage("are", "no", "s", act.name);
            return;
          }

          String verb = reviews.size() == 1 ? "is" : "are";
          String suffix = reviews.size() == 1 ? "" : "s";
          MessageCli.REVIEWS_FOUND.printMessage(
              verb, String.valueOf(reviews.size()), suffix, act.name);
          // find the reviews for the which activity and print them out.
          for (Review review : reviews) {
            review.print();
          }
          return;
        }
      }
    }

    // Only reached if no matching activityId found at all
    MessageCli.ACTIVITY_NOT_FOUND.printMessage(activityId);
  }

  public void endorseReview(String fullReviewId) {
    for (Operator op : operators) {
      for (Activity act : op.activities) {
        for (Review rev : act.reviews) {
          if (rev.fullReviewId.equals(fullReviewId)) {
            if (rev instanceof PublicReview) {
              // Cast to PublicReview and call endorse method
              ((PublicReview) rev).endorse();
              return;
            } else {
              MessageCli.REVIEW_NOT_ENDORSED.printMessage(fullReviewId);
              return;
            }
          }
        }
      }
    }
    MessageCli.REVIEW_NOT_FOUND.printMessage(fullReviewId);
  }

  public void resolveReview(String reviewId, String response) {
    // if the reviewId is not found, then we will print the invalID REVIEW iD and return.
    for (Operator op : operators) {
      for (Activity act : op.activities) {
        for (Review rev : act.reviews) {
          if (rev.fullReviewId.equals(reviewId)) {
            if (rev instanceof PrivateReview) {
              ((PrivateReview) rev).respond(response);
              MessageCli.REVIEW_RESOLVED.printMessage(reviewId);
              return;
            } else {
              MessageCli.REVIEW_NOT_RESOLVED.printMessage(reviewId);
              return;
            }
          }
        }
      }
    }
    MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
  }

  public void uploadReviewImage(String reviewId, String imageName) {

    for (Operator op : operators) {
      for (Activity act : op.activities) {
        for (Review rev : act.reviews) {
          if (rev.fullReviewId.equals(reviewId)) {
            if (rev instanceof ExpertReview) {
              ((ExpertReview) rev).addImage(imageName);
              MessageCli.REVIEW_IMAGE_ADDED.printMessage(imageName, reviewId);
              return;
            } else {
              MessageCli.REVIEW_IMAGE_NOT_ADDED_NOT_EXPERT.printMessage(
                  reviewId); // optional, or custom msg
              return;
            }
          }
        }
      }
    }

    // If we reach here, no review was found
    MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
  }

  public void displayTopActivities() {
    if (operators.isEmpty()) {
      MessageCli.NO_REVIEWED_ACTIVITIES.printMessage();
      return;
    }

    List<String> topActivityNames = new ArrayList<>();
    int topAverageRating = 0;
    boolean reviewedActivitiesFound = false;

    // Iterate through each operator and their activities
    for (Operator op : operators) {
      boolean operatorHasReviewedActivities =
          false; // Flag to check if the operator has reviewed activities

      for (Activity act : op.activities) {

        if (!act.reviews.isEmpty()) {
          reviewedActivitiesFound = true; // Mark that we've found reviewed activities
          int averageRating = act.getAverageRating();

          // If we find a new top rating, reset the list and update the rating
          if (averageRating > topAverageRating) {
            topAverageRating = averageRating;
            topActivityNames.clear(); // Clear previous top activities
            topActivityNames.add(act.name);
          }
          // If the rating matches the current top, add the activity to the list
          else if (averageRating == topAverageRating) {
            topActivityNames.add(act.name);
          }

          operatorHasReviewedActivities = true; // Mark operator as having reviewed activities
        }
      }

      // If no reviewed activities are found for this operator, print the location-specific message
      if (!operatorHasReviewedActivities) {
        MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(op.location);
      }
    }

    // Handle the case when reviewed activities are found, and we have top activities to display
    if (reviewedActivitiesFound) {
      for (String activityName : topActivityNames) {
        // Find the operator who runs the top activity
        for (Operator op : operators) {
          for (Activity act : op.activities) {
            if (act.name.equals(activityName)) {
              MessageCli.TOP_ACTIVITY.printMessage(
                  op.location, activityName, String.valueOf(topAverageRating));
              break; // Stop searching after finding the matching activity
            }
          }
        }
      }
    }
  }
}

// Feedback
// Formatting
// src/main/java/nz/ac/auckland/se281/OperatorManagementSystem.java:195: This brace is not correctly
// placed.

// src/main/java/nz/ac/auckland/se281/PrivateReview.java:33: This statement is missing braces.

// src/main/java/nz/ac/auckland/se281/PrivateReview.java:32: This statement is missing braces.

// src/main/java/nz/ac/auckland/se281/OperatorManagementSystem.java:191: This brace is not correctly
// placed.

// src/main/java/nz/ac/auckland/se281/OperatorManagementSystem.java:441: This brace is not correctly
// placed.

// Commenting
// src/main/java/nz/ac/auckland/se281/PublicReview.java:30: This method is not commented enough.

// src/main/java/nz/ac/auckland/se281/OperatorManagementSystem.java:298: This method is not
// commented enough.

// src/main/java/nz/ac/auckland/se281/PrivateReview.java:30: This method is not commented enough.

// src/main/java/nz/ac/auckland/se281/OperatorManagementSystem.java:351: This method is not
// commented enough.

// Private Instances
// src/main/java/nz/ac/auckland/se281/Activity.java:7: This instance should have a different access
// modifier.

// src/main/java/nz/ac/auckland/se281/Operator.java:11: This instance should have a different access
// modifier.

// src/main/java/nz/ac/auckland/se281/Activity.java:9: This instance should have a different access
// modifier.

// src/main/java/nz/ac/auckland/se281/Activity.java:8: This instance should have a different access
// modifier.

// src/main/java/nz/ac/auckland/se281/Operator.java:9: This instance should have a different access
// modifier.

// src/main/java/nz/ac/auckland/se281/Activity.java:10: This instance should have a different access
// modifier.

// src/main/java/nz/ac/auckland/se281/Operator.java:8: This instance should have a different access
// modifier.

// src/main/java/nz/ac/auckland/se281/Operator.java:10: This instance should have a different access
// modifier.
