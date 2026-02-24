package com.nt.core;

import java.util.Optional;

import com.nt.entity.FlightDetails;

public class SolutionOptionalTest {
	
	public static  Optional<FlightDetails>  showDetailsById(int id) {
		if(id>0) {
			return Optional.of(new FlightDetails(id,"AABB123","indigo","Airbus",100L,10,false));
		}
		else {
			return Optional.empty();
		}
	}

	 public static void main(String[] args) {
		 Optional<FlightDetails>  opt=SolutionOptionalTest.showDetailsById(-100);
		  if(opt.isPresent()) {
			   System.out.println("data present::"+opt.get());
		  }
		  else {
			  System.out.println("Data not present");
		  }
	}
	
}
