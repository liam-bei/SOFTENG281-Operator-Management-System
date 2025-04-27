package nz.ac.auckland.se281;

import java.util.ArrayList;

public abstract class Review {
  protected String name;
  protected int rating;
  protected String comment;
  protected String id;
  protected Activity activity;

  public Review(Activity inputActivity, String[] options, int offset) {
    this.name = options[0];
    this.rating = Integer.parseInt(options[1 + offset]);
    if (this.rating < 1) {
      this.rating = 1;
    } else if (this.rating > 5) {
      this.rating = 5;
    }
    this.comment = options[2 + offset];
    this.activity = inputActivity;
    this.id =
        inputActivity.getId() + "-R" + Integer.toString(inputActivity.getReviews().size() + 1);
  }

  public String getId() {
    return this.id;
  }

  public String getName() {
    return this.name;
  }

  public int getRating() {
    return this.rating;
  }

  public String getComment() {
    return this.comment;
  }

  public boolean isResolved() {
    return false;
  }

  public String getResponse() {
    return "-";
  }

  public String getEmail() {
    return "-";
  }

  public boolean isRecommended() {
    return false;
  }

  public boolean isAnonymous() {
    return false;
  }

  public boolean isEndorsed() {
    return false;
  }

  public void setEndorsed() {}

  public void setResolved() {}

  public void setResponse(String response) {
    this.comment = response;
  }

  public void addImage(String image) {}

  public ArrayList<String> getImages() {
    return null;
  }
}
