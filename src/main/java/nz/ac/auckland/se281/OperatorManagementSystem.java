package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  public void searchOperators(String keyword) {
    MessageCli.OPERATORS_FOUND.printMessage("are","no","s","."); 
  }

  public void createOperator(String operatorName, String location) {

    Location LocationFound = Location.fromString(location);
    String locationAsString = LocationFound.getFullName();
    String abbreLocation = LocationFound.getLocationAbbreviation();
    String[] words = operatorName.split(" ");
    String initial = "";
     for (String word : words) {
            initial += word.charAt(0);
        }

        
    String threeDigitNumber = "001";

        
    String operator_ID = initial + "-" + abbreLocation + "-" + threeDigitNumber;

        
      MessageCli.OPERATOR_CREATED.printMessage(operatorName, operator_ID, locationAsString);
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
