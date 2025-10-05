package com.jap.lambdas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Main class for demonstrating travel planner functionalities.
 */
public class TravelPlannerMainDemo {

  public static void main(String[] args) {
    TravelPlannerServiceAccommodation travelPlannerService = initializeTravelPlannerService();
    TravelPlannerFlightsService travelPlannerServiceFlights = initializeTravelPlannerServiceFlight();
    printAllFlights(travelPlannerServiceFlights);
    filterAndPrintFlights(travelPlannerServiceFlights);
    sortByPriceAndPrintFlights(travelPlannerServiceFlights);
    sortByRatingAndPrintFlights(travelPlannerServiceFlights);
    removeFlightAndPrintFlights(travelPlannerServiceFlights);
    printAllAccommodation(travelPlannerService);
    filterAndPrintAccommodation(travelPlannerService);
    sortByPriceAndPrintAccommodation(travelPlannerService);
    sortByRatingAndPrintAccommodation(travelPlannerService);
    filterAccommodationsByAmenity(travelPlannerService, "Pool");
  }

  // Method to initialize TravelPlannerFlightsService
  private static TravelPlannerFlightsService initializeTravelPlannerServiceFlight() {
    TravelPlannerFlightsService travelPlannerServiceFlights = new TravelPlannerFlightsService();
    // Initialize flights
    List<Flight> flights = new ArrayList<>();
    Flight flight1 = new Flight("F1", "Airline1", "Departure1", "Arrival1", 200.0, 4.5);
    Flight flight2 = new Flight("F2", "Airline2", "Departure2", "Arrival2", 300.0, 4.2);
    Flight flight3 = new Flight("F3", "Airline3", "Departure3", "Arrival3", 250.0, 5.0);
    Flight flight4 = new Flight("F4", "Airline4", "Departure4", "Arrival4", 450.0, 3.5);
    Flight flight5 = new Flight("F5", "Airline5", "Departure5", "Arrival5", 300.0, 4.2);
    flights.add(flight1);
    flights.add(flight2);
    flights.add(flight3);
    flights.add(flight4);
    flights.add(flight5);
    flights.forEach(travelPlannerServiceFlights::addFlight);
    return travelPlannerServiceFlights;
  }

  // Method to initialize TravelPlannerServiceAccommodation
  private static TravelPlannerServiceAccommodation initializeTravelPlannerService() {
    TravelPlannerServiceAccommodation travelPlannerServiceAccommodation = new TravelPlannerServiceAccommodation();
    // Add accommodations, activities, etc. similarly
    List<Accommodation> accommodations = new ArrayList<>();

    Accommodation accommodation1 = new Accommodation("A1", "Hotel1", "Location1", 100.0, 4.0,
        Arrays.asList("Wifi", "Breakfast"));
    Accommodation accommodation2 = new Accommodation("A2", "Hotel2", "Location2", 120.0, 4.2,
        Arrays.asList("Pool", "Gym"));
    Accommodation accommodation3 = new Accommodation("A3", "Hotel3", "Location3", 200.0, 4,
        Arrays.asList("Pool", "Gym"));
    Accommodation accommodation4 = new Accommodation("A4", "Hotel4", "Location4", 150.0, 3.8,
        Arrays.asList("Pool", "Gym", "Breakfast"));

    accommodations.add(accommodation1);
    accommodations.add(accommodation2);
    accommodations.add(accommodation3);
    accommodations.add(accommodation4);
    accommodations.forEach(travelPlannerServiceAccommodation::addAccommodation);
    return travelPlannerServiceAccommodation;
  }

  // Method to print all flights
  public static void printAllFlights(TravelPlannerFlightsService travelPlannerServiceFlights) {
    System.out.println("All Flights:");
    travelPlannerServiceFlights.getFlights().forEach(System.out::println);
  }

  // Method to filter and print flights with price less than 300
  public static void filterAndPrintFlights(
      TravelPlannerFlightsService travelPlannerServiceFlights) {
    System.out.println("\nFlights with Price less than 300:");
    // Filter and display flights
    List<Flight> filteredFlights = travelPlannerServiceFlights.filterFlights(
        flight -> flight.getPrice() < 300);
    filteredFlights.forEach(System.out::println);
  }

  // Method to sort flights by price and print
  public static void sortByPriceAndPrintFlights(
      TravelPlannerFlightsService travelPlannerServiceFlights) {
    System.out.println("\nFlights Sorted by Price:");
    // Sort and display flights
    List<Flight> flightsSortByPrice = travelPlannerServiceFlights.sortFlights(
        Comparator.comparingDouble(Flight::getPrice));
    flightsSortByPrice.forEach(System.out::println);
  }

  // Method to sort flights by rating and print
  public static void sortByRatingAndPrintFlights(
      TravelPlannerFlightsService travelPlannerServiceFlights) {
    System.out.println("\nFlights Sorted by Rating:");
    // Sort and display flights
    List<Flight> flightsSortedByRating = travelPlannerServiceFlights.sortFlights(
        Comparator.comparingDouble(Flight::getRatings).reversed());
    flightsSortedByRating.forEach(System.out::println);
  }

  // Method to remove a flight and print updated list
  public static void removeFlightAndPrintFlights(
      TravelPlannerFlightsService travelPlannerServiceFlights) {
    System.out.println("Remove flight with Flight no");
    boolean found = travelPlannerServiceFlights.removeFlight("f1");
    if (found) {
      System.out.println("true");
    } else {
      System.out.println("false");
    }
  }


  // Method to print all accommodations
  public static void printAllAccommodation(TravelPlannerServiceAccommodation travelPlannerService) {
    System.out.println("All Accommodation:");
    // Display all accommodations
    travelPlannerService.getAccommodations().forEach(System.out::println);
  }

  // Method to filter and print accommodations with price less than 300
  public static void filterAndPrintAccommodation(
      TravelPlannerServiceAccommodation travelPlannerService) {
    System.out.println("\nAccommodation with Price less than 300:");
    // Filter and display accommodations
    List<Accommodation> filteredAccommodations = travelPlannerService.filterAccommodations(
        accommodation -> accommodation.getPricePerNight() < 300);
    filteredAccommodations.forEach(System.out::println);
  }

  // Method to sort accommodations by price and print
  public static void sortByPriceAndPrintAccommodation(
      TravelPlannerServiceAccommodation travelPlannerService) {
    System.out.println("\nAccommodation Sorted by Price:");
    // Sort and display accommodations
    List<Accommodation> sortedAccommodationByPrice = travelPlannerService.sortAccommodations(
        Comparator.comparingDouble(Accommodation::getPricePerNight));
    sortedAccommodationByPrice.forEach(System.out::println);
  }

  // Method to sort accommodations by rating and print
  public static void sortByRatingAndPrintAccommodation(
      TravelPlannerServiceAccommodation travelPlannerService) {
    System.out.println("\nAccommodation Sorted by Rating:");
    // Sort and display accommodations
    List<Accommodation> sortedAccommodationByRating = travelPlannerService.sortAccommodations(
        Comparator.comparingDouble(Accommodation::getRatings).reversed());
    sortedAccommodationByRating.forEach(System.out::println);
  }

  // Method to filter accommodations by amenity and print
  public static void filterAccommodationsByAmenity(
      TravelPlannerServiceAccommodation travelPlannerService, String amenity) {
    System.out.println("Accommodations with " + amenity + " amenity:");
    // Filter and display accommodations
    List<Accommodation> filteredAccommodationByAmenity = travelPlannerService.filterAccommodationsByAmenity(
        amenity);
    filteredAccommodationByAmenity.forEach(System.out::println);
  }
}
