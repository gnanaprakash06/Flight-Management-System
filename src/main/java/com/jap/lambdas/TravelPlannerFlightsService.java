package com.jap.lambdas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class TravelPlannerFlightsService {

  private List<Flight> flights;

  // Constructor
  public TravelPlannerFlightsService() {
    // Initialize the flights list
    flights = new ArrayList<>();
  }

  // Method to add a flight
  public void addFlight(Flight flight) {
    if (!flights.contains(flight)) {
      flights.add(flight);
    }
  }

  //Method to remove a flight
  public boolean removeFlight(String flightId) {
    Iterator<Flight> iterator = flights.iterator();
    while (iterator.hasNext()) {
      Flight flight = iterator.next();
      if (flight.getId().equalsIgnoreCase(flightId)) {
        iterator.remove();
        return true;
      }
    }
    return false;
  }

  // Method to get all flights
  public List<Flight> getFlights() {
    return flights;
  }

  // Method to filter flights based on predicate
  public List<Flight> filterFlights(Predicate<Flight> predicate) {
    return flights.stream().filter(predicate).collect(Collectors.toList());
  }

  //Method to sort a flight using comparators
  public List<Flight> sortFlights(Comparator<Flight> comparator) {
    return flights.stream().sorted(comparator).collect(Collectors.toList());

  }

  //Comparator for sorting flights by ticket price.
  public Comparator<Flight> sortByTicketPrice() {
    return Comparator.comparingDouble(Flight::getPrice);
  }

  // Comparator for sorting flights by departure time.
  public Comparator<Flight> sortByDepartureTime() {
    return Comparator.comparing(Flight::getDepartureAirport);
  }

  // Comparator for sorting flights by arrival time.
  public Comparator<Flight> sortByArrivalTime() {
    return Comparator.comparing(Flight::getArrivalAirport);
  }
}
