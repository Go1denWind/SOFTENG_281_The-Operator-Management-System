  package nz.ac.auckland.se281;

  import java.util.ArrayList;

  import java.util.List;

  import nz.ac.auckland.se281.Types.Location;
  

  public class OperatorManagementSystem {

    // Do not change the parameters of the constructor
    public OperatorManagementSystem() {}

    private List<String> storeOperatorNames = new ArrayList<>();
    private List<String> storeLocations = new ArrayList<>();
  
    public void searchOperators(String keyword) {
      MessageCli.OPERATORS_FOUND.printMessage("are","no","s","."); 
    }
      

    public void createOperator(String operatorName, String location) {


        Location LocationFound = Location.fromString(location);

        if (LocationFound == null) {
            MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.printMessage(location);
            return;
        }

        storeLocations.add(location);

        if (storeOperatorNames.contains(operatorName)) {
            MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(
                operatorName, LocationFound.getFullName()
            );
            return;
        }
        storeOperatorNames.add(operatorName);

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
        MessageCli.OPERATORS_FOUND.printMessage("is","1","",":");
        MessageCli.OPERATOR_ENTRY.printMessage(operatorName, operator_ID, LocationFound.getFullName());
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
