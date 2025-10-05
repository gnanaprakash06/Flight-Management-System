package com.jap.lambdas;

import java.util.Comparator;

public class TravelOptionComparator {

  //Comparator for sorting travel options by flight ticket price.
  public static Comparator<Flight> sortByFlightTicketPrice() {
    return Comparator.comparingDouble(Flight::getPrice);
  }

  // Comparator for sorting travel options by accommodation price per night.
  public static Comparator<Accommodation> sortByAccommodationPricePerNight() {
    return Comparator.comparingDouble(Accommodation::getPricePerNight);
  }

  //Comparator for sorting travel options by ratings (either flight or accommodation)
  public static <T> Comparator<T> sortByRatings() {
    return (o1, o2) -> {
      if (o1.getClass() != o2.getClass()) {
        throw new IllegalArgumentException(
            "Incompatible types for comparison: " + o1.getClass() + " and " + o2.getClass());
      }
      if (o1 instanceof Flight && o2 instanceof Flight) {
        return Double.compare(((Flight) o2).getRatings(), ((Flight) o1).getRatings());
      }

      if (o1 instanceof Accommodation && o2 instanceof Accommodation) {
        return Double.compare(((Accommodation) o2).getRatings(), ((Accommodation) o1).getRatings());
      }
      throw new IllegalArgumentException("Unsupported type for comparison: " + o1.getClass());
    };
  }
}
