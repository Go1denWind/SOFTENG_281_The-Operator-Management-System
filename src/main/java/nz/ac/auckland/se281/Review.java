package nz.ac.auckland.se281;
//Public Review are visible to everyone. They are added by customers who have experienced the activity,reviewer’s name, rating, and comments.
//Anonymous review wont print the name of the reviewer, but will print the rating and comments.
//Admin can endorse the review, which will get marked when printed.


//Private Review are only visible to the operator.They include the reviewer’s name, email, rating, and comments. 
//The customer can also request a follow-up response from the operator, where a response is actioned to resolve the review. 
//If the customer does not request a follow-up response, then the review is marked as resolved when printed (with the response “-“ used).


//Expert reviews are reviews that are added by experts in the field. They are visible to everyone. 
// They include the reviewer’s name, rating, comments, and whether they recommend the activity.
//Experts can also upload images to support their review.
public abstract class Review {
  protected String fullReviewId;
  protected String id;
  protected String rating;
  protected String comment;
  

  public Review( String fullReviewId,String id, String rating, String comment) {
    this.id = id;
    this.rating = rating;
    this.comment = comment;
    this.fullReviewId = fullReviewId;
  }

  public String getId() {
    return id;
  }
  
  public String getRating() {
    return rating;
}

  public abstract void print(); // Implement in each subclass
}