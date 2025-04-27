package nz.ac.auckland.se281;

public abstract class Review {
  protected String name;
  protected int rating;
  protected String comment;
  protected String id;
  protected Activity activity;

  public Review(Activity inputActivity, String[] options) {
    this.name = options[0];
    this.rating = Integer.parseInt(options[2]);
    this.comment = options[3];
    this.activity = inputActivity;
    this.id = inputActivity.getId() + "-" + Integer.toString(inputActivity.getReviews().size() + 1);
  }

  public String getId() {
    return this.id;
  }
}
