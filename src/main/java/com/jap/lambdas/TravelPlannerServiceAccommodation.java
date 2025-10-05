package com.jap.lambdas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class TravelPlannerServiceAccommodation {

  private List<Accommodation> accommodations;

  // Constructor
  public TravelPlannerServiceAccommodation() {
    this.accommodations = new ArrayList<>();
  }

  // Method to add an accommodation
  public void addAccommodation(Accommodation accommodation) {
    if (!accommodations.contains(accommodation)) {
      accommodations.add(accommodation);
    }

  }

  // Method to remove accommodation by id
  public boolean removeAccommodation(String accommodationId) {
    Iterator<Accommodation> iterator = accommodations.iterator();
    while (iterator.hasNext()) {
      Accommodation accommodation = iterator.next();
      if (accommodation.getId().equalsIgnoreCase(accommodationId)) {
        iterator.remove();
        return true;
      }
    }
    return false;
  }

  // Method to get all accommodations
  public List<Accommodation> getAccommodations() {
    return new ArrayList<>(accommodations);
  }

  // Method to filter accommodations based on a predicate
  public List<Accommodation> filterAccommodations(Predicate<Accommodation> predicate) {
    return accommodations.stream().filter(predicate).collect(Collectors.toList());
  }

  // Method to sort accommodations using a comparator
  public List<Accommodation> sortAccommodations(Comparator<Accommodation> comparator) {
    return accommodations.stream().sorted(comparator).collect(Collectors.toList());
  }

  // Method to filter accommodations by amenity
  public List<Accommodation> filterAccommodationsByAmenity(String amenity) {
    return accommodations.stream().filter(accommodation -> accommodation.hasAmenity(amenity))
        .collect(Collectors.toList());
  }
}
