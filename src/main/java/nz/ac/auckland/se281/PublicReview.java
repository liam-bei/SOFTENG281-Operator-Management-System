package nz.ac.auckland.se281;

public class PublicReview extends Review {
  private boolean endorsed = false;
  private boolean anonymous;

  public PublicReview(Activity activity, String[] options) {
    super(activity, options, 1);
    if (options[1].equals("y")) {
      this.anonymous = true;
    } else {
      this.anonymous = false;
    }
  }

  public boolean isAnonymous() {
    return this.anonymous;
  }

  public boolean isEndorsed() {
    return this.endorsed;
  }

  public void setEndorsed() {
    this.endorsed = true;
  }
}
