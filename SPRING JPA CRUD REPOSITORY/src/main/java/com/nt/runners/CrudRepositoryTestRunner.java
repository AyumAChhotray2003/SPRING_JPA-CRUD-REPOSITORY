//CrudRepositoryTestRunner.java
package com.nt.runners;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.FlightDetails;
import com.nt.service.IFlightMgmtService;

@Component
public class CrudRepositoryTestRunner implements CommandLineRunner {
	@Autowired
	private IFlightMgmtService  flightService;

	@Override
	public void run(String... args) throws Exception {
		
		/*try {
			 //prepare Entity object
			  FlightDetails  details=new FlightDetails("FF1122","Indigo","airbus",100);
			  details.setGovtCompany(false);
			  //invoke the method
			String  msg=flightService.registerFlight(details);
			System.out.println(msg);
		}//try
		catch(Exception e) {
			e.printStackTrace();
		}*/
			
		
			try {
				FlightDetails details1=new FlightDetails("145466AA", "AirIndia", "AirBus", 150L,10,false);
				FlightDetails details2=new FlightDetails("11461AA", "Qhathat Airways", "AirBus", 660L,10,false);
				FlightDetails details3=new FlightDetails("11411AB", "Pacific Airways", "AirBus", 661L,12,false);
				FlightDetails details4=new FlightDetails("11411BB", "AirIndia", "AirBus", 111L,12,false);
				FlightDetails details5=new FlightDetails("11411BC", "AirIndia", "AirBus", 121L,12,true);
				FlightDetails details6=new FlightDetails("11411BD", "AirIndia", "AirBus", 131L,12,true);
				
				List<FlightDetails>  list=List.of(details1,details2,details3,details4,details5,details6);
				String msg=flightService.regsiterFlights(list);
				System.out.println(msg);
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		
/*try {
	long count=flightService.showRecordsCount();
	System.out.println("Recods count::"+count);
}
catch(Exception e) {
	e.printStackTrace();
}*/
		
/* try {
	 boolean flag=flightService.checkFlightAvaibilityById(1);
	 System.out.println(flag?"Flight avaialable":"Fligh not available");
 }
 catch(Exception e) {
	 e.printStackTrace();
 }*/
		
/*try {
	Iterable<FlightDetails>  it=flightService.showAllFlightDetails();
	it.forEach(System.out::println);
}
catch(Exception e) {
	e.printStackTrace();
}*/
		
/*try {
	flightService.showFlightsByIds(Arrays.asList(1,4,6,10,11)).forEach(System.out::println);
}
catch(Exception e) {
	e.printStackTrace();
}*/
		
/*	try {
		Optional<FlightDetails> opt=flightService.showFlightById(11);
		if(opt.isPresent()) {
			System.out.println("Flight Details are ::"+opt.get());
		}
		else {
			System.out.println("Flight not found");
		}
			
	}
   catch(Exception e) {
	   e.printStackTrace();
   }*/

/*try {
   FlightDetails  details=flightService.fetchFlightById(121);
   System.out.println(details);
}
catch(Exception e) {
	e.printStackTrace();
}*/
/*try {
	String msg=flightService.viewFlightById(112);
	System.out.println(msg);
}
catch(Exception e) {
   e.printStackTrace();
}*/
/*try {
	FlightDetails  details=flightService.displayFlightById(122);
	System.out.println(details);
}
catch(Exception e) {
	e.printStackTrace();
}
*/		
/*	try {
		String  msg=flightService.updateFlightCapacity(112, 10.0);
		System.out.println(msg);
	}
	catch(Exception e) {
		e.printStackTrace();
	}*/
/*	try {
		FlightDetails  details=new FlightDetails(126,"14546AA11","AirIndia Express+ ","AirBus++",210L,10,true);
		String msg=flightService.registerOrUpdateFlightDetails(details);
		System.out.println(msg);
	}
	catch(Exception e) {
		e.printStackTrace();
	}*/
		
/*try {
	String msg=flightService.removeFlightById(122);
	System.out.println(msg);
}
catch(Exception e) {
	e.printStackTrace();
}*/
		
/*try {
	String msg=flightService.removeFlightsByIds(List.of(1,2,10,35,66));
	System.out.println(msg);
}
catch(Exception e) {
	e.printStackTrace();
}*/
		
/*try {
	String msg=flightService.removeAllFlights();
	System.out.println(msg);
}
catch(Exception e) {
	e.printStackTrace();
}*/
		
		
		
		
		
	}//main
}//class
