package nz.ac.auckland.se281;

public class PrivateReview extends Review {
  private String email;
  private boolean resolved;
  private String response = "-";

  public PrivateReview(Activity activity, String[] options) {
    super(activity, options, 1);
    this.email = options[1];
    if (options[4].equals("y")) {
      this.resolved = false;
    } else {
      this.resolved = true;
    }
  }

  public String getEmail() {
    return this.email;
  }

  public boolean isResolved() {
    return this.resolved;
  }

  public String getResponse() {
    return this.response;
  }

  public void setResponse(String response) {
    this.response = response;
  }

  public void setResolved() {
    this.resolved = true;
  }
}
