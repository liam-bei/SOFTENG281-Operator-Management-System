package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.Location;

public class Operator {

  private String name;
  private Location location;
  private String id;

  public Operator(String inputName, Location inputLocation, int idNum) {
    this.name = inputName;
    this.location = inputLocation;

    // getting operator abbreviation
    String[] words = inputName.split(" ");
    String operatorAbbreviation = "";
    for (String word : words) {
      operatorAbbreviation = operatorAbbreviation + word.charAt(0);
    }
    operatorAbbreviation = operatorAbbreviation.toUpperCase();

    // getting operator location abbreviation
    String locationAbbreviation = location.getLocationAbbreviation();

    // getting operator 3 digit number
    String idNumString = Integer.toString(idNum);
    int length = idNumString.length();
    if (length == 1) {
      idNumString = "00" + idNumString;
    } else if (length == 2) {
      idNumString = "0" + idNumString;
    }

    this.id = operatorAbbreviation + "-" + locationAbbreviation + "-" + idNumString;
  }

  public Location getLocation() {
    return this.location;
  }

  public String getId() {
    return this.id;
  }

  public String getName() {
    return this.name;
  }
}
