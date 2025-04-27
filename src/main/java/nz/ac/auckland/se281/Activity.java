package nz.ac.auckland.se281;

import java.util.ArrayList;
import nz.ac.auckland.se281.Types.ActivityType;

public class Activity {
  private String name;
  private String id;
  private Operator operator;
  private ActivityType type;
  private ArrayList<Review> reviews = new ArrayList<>();

  public Activity(String inputName, Operator inputOperator, String inputType) {
    this.name = inputName;
    this.operator = inputOperator;
    this.type = ActivityType.fromString(inputType);

    int activityNum = inputOperator.getActivities().size() + 1;
    String activityNumString = Integer.toString(activityNum);
    int length = activityNumString.length();
    if (length == 1) {
      activityNumString = "00" + activityNumString;
    } else if (length == 2) {
      activityNumString = "0" + activityNumString;
    }

    this.id = inputOperator.getId() + "-" + activityNumString;
  }

  public String getName() {
    return this.name;
  }

  public String getId() {
    return this.id;
  }

  public Operator getOperator() {
    return this.operator;
  }

  public ActivityType getType() {
    return this.type;
  }

  public ArrayList<Review> getReviews() {
    return this.reviews;
  }

  public void addReview(Review review) {
    this.reviews.add(review);
  }
}
