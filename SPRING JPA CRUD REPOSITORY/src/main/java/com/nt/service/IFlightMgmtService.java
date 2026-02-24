package com.nt.service;

import java.util.List;
import java.util.Optional;

import com.nt.entity.FlightDetails;

public interface IFlightMgmtService {
   public  String   registerFlight(FlightDetails  details);
   public  String    regsiterFlights(List<FlightDetails>  list);
   public  long  showRecordsCount();
   public  boolean  checkFlightAvaibilityById(int id);
   public   Iterable<FlightDetails>  showAllFlightDetails();
   public    Iterable<FlightDetails>  showFlightsByIds(List<Integer> ids);
   public    Optional<FlightDetails>  showFlightById(Integer id);
   public    FlightDetails  fetchFlightById(Integer id);
   public    String  viewFlightById(Integer id);
   public  FlightDetails  displayFlightById(int id);
   public   String    updateFlightCapacity(int id , double  hikePercent);
   public   String     registerOrUpdateFlightDetails(FlightDetails details);
   public  String  removeFlightById(int id);
   public  String removeFlightsByIds(List<Integer> ids);
   public  String   removeAllFlights();
   
   
  
}
