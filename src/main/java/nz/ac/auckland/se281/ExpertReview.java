package nz.ac.auckland.se281;

import java.util.ArrayList;

public class ExpertReview extends Review {
  private boolean recommend;
  private ArrayList<String> images = new ArrayList<>();

  public ExpertReview(Activity activity, String[] options) {
    super(activity, options, 0);
    if (options[3].equals("y")) {
      this.recommend = true;
    } else {
      this.recommend = false;
    }
  }

  public boolean isRecommended() {
    return this.recommend;
  }

  public void addImage(String image) {
    this.images.add(image);
  }

  public ArrayList<String> getImages() {
    return this.images;
  }
}
