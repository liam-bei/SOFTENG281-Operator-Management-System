package nz.ac.auckland.se281;

import java.util.ArrayList;
import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {
  private ArrayList<Operator> operators;

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {
    operators = new ArrayList<>();
  }

  public void searchOperators(String keyword) {

    // create an array list to store operators that match the keyword
    ArrayList<Operator> searchResults = new ArrayList<>();
    keyword = keyword.toLowerCase();
    keyword = keyword.strip();
    // the keyword "*" means all operators
    if (keyword.equals("*")) {
      searchResults = operators;
    } else { // if the keyword is not "*", search for the keyword in operator names and locations
      // (not case sensitive)
      for (Operator op : operators) {
        if (op.getLocation().getNameTeReo().toLowerCase().strip().contains(keyword)) {
          searchResults.add(op);
        } else if (op.getLocation().getNameEnglish().toLowerCase().strip().contains(keyword)) {
          searchResults.add(op);
        } else if (op.getLocation()
            .getLocationAbbreviation()
            .toLowerCase()
            .strip()
            .contains(keyword)) {
          searchResults.add(op);
        } else if (op.getName().toLowerCase().strip().contains(keyword)) {
          searchResults.add(op);
        }
      }
    }

    int size = searchResults.size();
    String sizeString = Integer.toString(size);

    if (size == 0) {
      MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
    } else if (searchResults.size() == 1) {
      MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
      for (Operator op : searchResults) {
        MessageCli.OPERATOR_ENTRY.printMessage(
            op.getName(), op.getId(), (op.getLocation()).getFullName());
      }
    } else {
      MessageCli.OPERATORS_FOUND.printMessage("are", sizeString, "s", ":");
      for (Operator op : searchResults) {
        MessageCli.OPERATOR_ENTRY.printMessage(
            op.getName(), op.getId(), (op.getLocation()).getFullName());
      }
    }
  }

  public void createOperator(String operatorName, String location) {
    // finding the location from the input
    Location foundLocation = Location.fromString(location);
    // checking the location is valid
    if (foundLocation == null) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.printMessage(location);
      return;
    }
    // checking operatorName is valid
    operatorName = operatorName.strip();
    if (operatorName.length() < 3) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.printMessage(operatorName);
      return;
    }
    // checking that operator doesnt already exist
    for (Operator op : operators) {
      if (op.getName().equals(operatorName) && op.getLocation().equals(foundLocation)) {
        MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(
            operatorName, foundLocation.getFullName());
        return;
      }
    }

    // checking how many operators already exist in this location
    int operatorNumber = 1;
    for (Operator op : operators) {
      if (op.getLocation() == foundLocation) {
        operatorNumber += 1;
      }
    }
    // creating the new operator
    Operator newOperator = new Operator(operatorName, foundLocation, operatorNumber);
    operators.add(newOperator);

    // getting the operator id
    String operatorId = newOperator.getId();

    // printing the successfully created message
    MessageCli.OPERATOR_CREATED.printMessage(operatorName, operatorId, foundLocation.getFullName());
  }

  public void viewActivities(String operatorId) {
    for (Operator op : operators) { // loop through all operators to find the one with the given id
      if (op.getId().equals(operatorId)) {
        if (op.getActivities().size()
            == 1) { // if there is only one activity, print it out with correct formatting
          MessageCli.ACTIVITIES_FOUND.printMessage("is", "1", "y", ":");
          for (Activity activity : op.getActivities()) {
            MessageCli.ACTIVITY_ENTRY.printMessage(
                activity.getName(), activity.getId(), activity.getType().toString(), op.getName());
          }
          return;
        } else if (op.getActivities().size()
            > 1) { // if there is more than one activity, print them out with correct formatting
          MessageCli.ACTIVITIES_FOUND.printMessage(
              "are", Integer.toString(op.getActivities().size()), "ies", ":");
          for (Activity activity : op.getActivities()) {
            MessageCli.ACTIVITY_ENTRY.printMessage(
                activity.getName(), activity.getId(), activity.getType().toString(), op.getName());
          }
          return;
        } else { // if there are no activities, print out the message with correct formatting
          MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
          return;
        }
      }
    }
    // if the operator id is not found, print an error message
    MessageCli.OPERATOR_NOT_FOUND.printMessage(operatorId);
  }

  public void createActivity(String activityName, String activityType, String operatorId) {
    Operator operator = null;
    activityName = activityName.strip();
    // activity name must be at least 3 characters long
    if (activityName.length() < 3) {
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_ACTIVITY_NAME.printMessage(activityName);
      return;
    }
    // find the operator with the given id
    for (Operator op : operators) {
      if (op.getId().equals(operatorId)) {
        operator = op;
        break;
      }
    }
    // if the operator is not found, print an error message
    if (operator == null) {
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_OPERATOR_ID.printMessage(operatorId);
      return;
    }
    // create the new activity, print the success message, and add it to the operator's list of
    // activities
    Activity newActivity = new Activity(activityName, operator, activityType);
    MessageCli.ACTIVITY_CREATED.printMessage(
        newActivity.getName(),
        newActivity.getId(),
        newActivity.getType().toString(),
        operator.getName());
    operator.addActivity(newActivity);
  }

  public void searchActivities(String keyword) {
    // create an array list to store activities that match the keyword
    ArrayList<Activity> searchResults = new ArrayList<>();
    if (keyword.equals("*")) { // if the keyword is "*", add all activities to the search results
      for (Operator op : operators) {
        searchResults.addAll(op.getActivities());
      }
    } else { // if the keyword is not "*", search for the keyword in activity names, types, and
      // locations
      // (not case sensitive)
      keyword = keyword.toLowerCase().strip();
      for (Operator op : operators) {
        for (Activity activity : op.getActivities()) {
          if (activity.getName().toLowerCase().contains(keyword)) {
            searchResults.add(activity);
          } else if (activity.getType().toString().toLowerCase().contains(keyword)) {
            searchResults.add(activity);
          } else if (activity
              .getOperator()
              .getLocation()
              .getNameEnglish()
              .toLowerCase()
              .contains(keyword)) {
            searchResults.add(activity);
          } else if (activity
              .getOperator()
              .getLocation()
              .getNameTeReo()
              .toLowerCase()
              .contains(keyword)) {
            searchResults.add(activity);
          } else if (activity
              .getOperator()
              .getLocation()
              .getLocationAbbreviation()
              .toLowerCase()
              .contains(keyword)) {
            searchResults.add(activity);
          }
        }
      }
    }
    // print the number of activities found and their details in the correct format
    if (searchResults.size() == 0) {
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
    }
    if (searchResults.size() == 1) {
      MessageCli.ACTIVITIES_FOUND.printMessage("is", "1", "y", ":");
      for (Activity activity : searchResults) {
        MessageCli.ACTIVITY_ENTRY.printMessage(
            activity.getName(),
            activity.getId(),
            activity.getType().toString(),
            activity.getOperator().getName());
      }
      return;
    } else if (searchResults.size() > 1) {
      MessageCli.ACTIVITIES_FOUND.printMessage(
          "are", Integer.toString(searchResults.size()), "ies", ":");
      for (Activity activity : searchResults) {
        MessageCli.ACTIVITY_ENTRY.printMessage(
            activity.getName(),
            activity.getId(),
            activity.getType().toString(),
            activity.getOperator().getName());
      }
      return;
    }
  }

  public void addPublicReview(String activityId, String[] options) {
    for (Operator op : operators) {
      for (Activity act : op.getActivities()) {
        if (act.getId().equals(activityId)) {
          PublicReview newPublicReview = new PublicReview(act, options);
          act.addReview(newPublicReview);
          MessageCli.REVIEW_ADDED.printMessage("Public", newPublicReview.getId(), act.getName());
          return;
        }
      }
    }
    // if the activity is not found, print an error message
    MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
  }

  public void addPrivateReview(String activityId, String[] options) {
    for (Operator op : operators) {
      for (Activity act : op.getActivities()) {
        if (act.getId().equals(activityId)) {
          PrivateReview newPrivateReview = new PrivateReview(act, options);
          act.addReview(newPrivateReview);
          MessageCli.REVIEW_ADDED.printMessage("Private", newPrivateReview.getId(), act.getName());
          return;
        }
      }
    }
    // if the activity is not found, print an error message
    MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
  }

  public void addExpertReview(String activityId, String[] options) {
    for (Operator op : operators) {
      for (Activity act : op.getActivities()) {
        if (act.getId().equals(activityId)) {
          ExpertReview newExpertReview = new ExpertReview(act, options);
          act.addReview(newExpertReview);
          MessageCli.REVIEW_ADDED.printMessage("Expert", newExpertReview.getId(), act.getName());
          return;
        }
      }
    }
    // if the activity is not found, print an error message
    MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
  }

  public void displayReviews(String activityId) {
    Activity activity;
    ArrayList<Review> searchResults = new ArrayList<>();
    // iterate through all operators and their activities to find the one with the given id
    for (Operator op : operators) {
      for (Activity act : op.getActivities()) {
        if (act.getId().equals(activityId)) {
          activity = act;
          searchResults = act.getReviews(); // get the reviews for the activity with the given id
          if (searchResults.size()
              == 0) { // if there are no reviews, print correctly formatted message
            MessageCli.REVIEWS_FOUND.printMessage("are", "no", "s", activity.getName());
            return;
          } else if (searchResults.size()
              == 1) { // if there is one review, print correctly formatted (singular) message
            MessageCli.REVIEWS_FOUND.printMessage("is", "1", "", activity.getName());
          } else {
            MessageCli.REVIEWS_FOUND
                .printMessage( // if there are multiple reviews, print correctly formatted (plural)
                    // message
                    "are", Integer.toString(searchResults.size()), "s", activity.getName());
          }
          for (Review review : searchResults) {
            // if the review is a public review, print details and if it is endorsed
            if (review instanceof PublicReview) {
              if (review.isAnonymous()) {
                MessageCli.REVIEW_ENTRY_HEADER.printMessage(
                    Integer.toString(review.getRating()),
                    "5",
                    "Public",
                    review.getId(),
                    "Anonymous");
              } else {
                MessageCli.REVIEW_ENTRY_HEADER.printMessage(
                    Integer.toString(review.getRating()),
                    "5",
                    "Public",
                    review.getId(),
                    review.getName());
              }
              MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(review.getComment());
              if (review.isEndorsed()) {
                MessageCli.REVIEW_ENTRY_ENDORSED.printMessage();
              }
            } else if (review
                instanceof
                PrivateReview) { // if the review is a private review, print details, if it is
              // resolved or requires follow-up and the response if applicable
              MessageCli.REVIEW_ENTRY_HEADER.printMessage(
                  Integer.toString(review.getRating()),
                  "5",
                  "Private",
                  review.getId(),
                  review.getName());
              MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(review.getComment());
              if (review.isResolved()) {
                MessageCli.REVIEW_ENTRY_RESOLVED.printMessage(review.getResponse());
              } else {
                MessageCli.REVIEW_ENTRY_FOLLOW_UP.printMessage(review.getEmail());
              }

            } else if (review
                instanceof
                ExpertReview) { // if the review is an expert review, print details, if it is
              // recommended and images
              MessageCli.REVIEW_ENTRY_HEADER.printMessage(
                  Integer.toString(review.getRating()),
                  "5",
                  "Expert",
                  review.getId(),
                  review.getName());
              MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(review.getComment());
              if (review.isRecommended()) {
                MessageCli.REVIEW_ENTRY_RECOMMENDED.printMessage();
              }
              if (review.getImages().size() > 0) {
                String images = "";
                for (String image : review.getImages()) {
                  images += image + ",";
                }
                images = images.substring(0, images.length() - 1);
                MessageCli.REVIEW_ENTRY_IMAGES.printMessage(images);
              }

              return;
            }
          }
        }
      }
    }
    // if the activity is not found, print an error message
    MessageCli.ACTIVITY_NOT_FOUND.printMessage(activityId);
  }

  public void endorseReview(String reviewId) {
    for (Operator op : operators) {
      for (Activity act : op.getActivities()) {
        for (Review review : act.getReviews()) {
          if (review.getId().equals(reviewId)) {
            if (review instanceof PublicReview) {
              review.setEndorsed();
              MessageCli.REVIEW_ENDORSED.printMessage(reviewId);
              return;
            } else {
              MessageCli.REVIEW_NOT_ENDORSED.printMessage(reviewId);
              return;
            }
          }
        }
      }
    }
    // if the review is not found, print an error message
    MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
  }

  public void resolveReview(String reviewId, String response) {
    for (Operator op : operators) {
      for (Activity act : op.getActivities()) {
        for (Review review : act.getReviews()) {
          if (review.getId().equals(reviewId)) {
            if (review instanceof PrivateReview) {
              review.setResolved();
              review.setResponse(response);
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
    // if the review is not found, print an error message
    MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    for (Operator op : operators) {
      for (Activity act : op.getActivities()) {
        for (Review review : act.getReviews()) {
          if (review.getId().equals(reviewId)) {
            if (review instanceof ExpertReview) {
              review.addImage(imageName);
              MessageCli.REVIEW_IMAGE_ADDED.printMessage(imageName, reviewId);
              return;
            } else {
              MessageCli.REVIEW_IMAGE_NOT_ADDED_NOT_EXPERT.printMessage(reviewId);
              return;
            }
          }
        }
      }
    }
    // if the review is not found, print an error message
    MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
  }

  public void displayTopActivities() {
    // iterate through all locations to find the top activity in each location
    for (Location loc : Location.values()) {
      Double topRating = 0.0;
      Activity topActivity = null;
      for (Operator op :
          operators) { // iterate through operators to find ones in the given location
        if (op.getLocation() != loc) {
          continue;
        }
        // iterate through activities of given operator to find the one with the highest rating
        for (Activity act : op.getActivities()) {
          double averageRating = 0;
          if (act.getReviews().size() > 0) {
            for (Review review : act.getReviews()) {
              if (review instanceof PublicReview) {
                averageRating += review.getRating();
              } else if (review instanceof ExpertReview) {
                averageRating += review.getRating();
              }
            }
            averageRating /= act.getReviews().size();
          }
          // check if the average rating is the highest so far
          if (averageRating > topRating) {
            topRating = averageRating;
            topActivity = act;
          }
        }
      }
      // if the top rating is still 0.0, there are no reviewed activities in this location
      if (topRating == 0.0) {
        MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(loc.getFullName());
        continue;
      }
      MessageCli.TOP_ACTIVITY.printMessage(
          loc.getFullName(), topActivity.getName(), Double.toString(topRating));
    }
  }
}
