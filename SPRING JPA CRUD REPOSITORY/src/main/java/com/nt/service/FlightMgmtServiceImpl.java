package com.nt.service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.FlightDetails;
import com.nt.repository.IFlightDetailsRepository;

@Service
public class FlightMgmtServiceImpl implements IFlightMgmtService {

    @Autowired
	private  IFlightDetailsRepository  flightRepo;

    
	@Override
	public String registerFlight(FlightDetails details) {
		System.out.println("repo obj class name::"+flightRepo.getClass()+"...."+Arrays.toString(flightRepo.getClass().getInterfaces()));
		System.out.println("mehtods ::"+Arrays.toString(flightRepo.getClass().getMethods()));
		//save object
		FlightDetails  savedDetails=flightRepo.save(details);
		int idVal=savedDetails.getFno();
		return  "Flight Details are saved with id value ::"+idVal;
	}

	@Override
	public String regsiterFlights(List<FlightDetails> list) {
		//use repo
		Iterable<FlightDetails>  savedList=flightRepo.saveAll(list);
		// get id values
		List<Integer> ids=StreamSupport.stream(savedList.spliterator(), false)
				                         .map(FlightDetails::getFno).collect(Collectors.toList());
		
		/*List<Integer>  ids=new ArrayList();
		savedList.forEach(fligh->{
			ids.add(fligh.getFno());
		});*/
		
		return  ids.size()+" no.of Flights are saved with id values ::"+ids;
	}
	
	@Override
	public long showRecordsCount() {
		long count=flightRepo.count();
		return count;
	}
	
	@Override
	public boolean checkFlightAvaibilityById(int id) {
	   Boolean  flag=flightRepo.existsById(id);
		return flag;
	}
	
	@Override
	public Iterable<FlightDetails> showAllFlightDetails() {
		return flightRepo.findAll();
	}

	@Override
	public Iterable<FlightDetails> showFlightsByIds(List<Integer> ids) {
		Iterable<FlightDetails>  it=flightRepo.findAllById(ids);
		return it;
	}
	
	@Override
	public Optional<FlightDetails> showFlightById(Integer id) {
		return flightRepo.findById(id);
	}
	
	/*@Override
	public FlightDetails fetchFlightById(Integer id) {
		Optional<FlightDetails>  opt=flightRepo.findById(id);
		if(opt.isPresent())
			  return  opt.get();
		else
			throw  new IllegalArgumentException("Invalid");
	}*/
	@Override
	public FlightDetails fetchFlightById(Integer id) {
		return flightRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid Id"));
	}
	
	@Override
	public String viewFlightById(Integer id) {
		Optional<FlightDetails>  opt=flightRepo.findById(id);
		if(opt.isEmpty()) {
			return " Flight not found";
		}
		return "Flight Details are ::"+opt.get();
	}
	
	@Override
	public FlightDetails displayFlightById(int id) {
		FlightDetails  details=flightRepo.findById(id).orElse(new FlightDetails("StandBy", "AirIndia","AirBus",100L,  10, false));
		return details;
	}

	@Override
	public String updateFlightCapacity(int id, double hikePercent) {
		//Load object
		Optional<FlightDetails>  opt=flightRepo.findById(id);
		if(opt.isPresent()) {
			FlightDetails  details=opt.get();
			details.setCapacity(Math.round(details.getCapacity()+ details.getCapacity()*hikePercent/100.0));
			//update the object
			  flightRepo.save(details);
			 return "Flight  Details are updated ";
		}
		return "Flight  is not found";
	}
	
	@Override
	public String registerOrUpdateFlightDetails(FlightDetails details) {
		//Load object
			Optional<FlightDetails>  opt=flightRepo.findById(details.getFno());
			if(opt.isPresent()) {
			   //update the object
			   flightRepo.save(details);
			   return  details.getFno()+" Flight Details are updated";
			}
			else {
				    //save the object
				     int idVal=flightRepo.save(details).getFno();
				   return  idVal+" Flight Details are saved ";
			}
	}
	
	@Override
	public String removeFlightById(int id) {
		//Load object
		Optional<FlightDetails>  opt=flightRepo.findById(id);
		if(opt.isPresent()) {
		     //delete the object
			  flightRepo.deleteById(id);
			return id+" Flight  is  deleted";
		}
		return id+" Flight is not found for deletion";
	}

	@Override
	public String removeFlightsByIds(List<Integer> ids) {
		//Load objects
		Iterable<FlightDetails>  it=flightRepo.findAllById(ids);
		 long count=StreamSupport.stream(it.spliterator() ,false).count();
		 if(count!=0) {
			 flightRepo.deleteAllById(ids);
			 return  count+" no.of flights are deleted";
		 }
		return count+" flights are not found for deletion";
	}
	
	@Override
	public String removeAllFlights() {
		//Load all objects
		Iterable<FlightDetails>  it=flightRepo.findAll();
		long count=StreamSupport.stream(it.spliterator(),false).count();
		if(count!=0) {
			flightRepo.deleteAll();
			return count+" no.of records are deleted ..now table is empty";
		}
		else {
			return  "Table is already in empty mode. So no records found for deletion";
		}
	}

}
