package com.nt.core;

import com.nt.entity.FlightDetails;

public class ProblemOptionalTest {
	
	public static   FlightDetails  showDetailsById(int id) {
		if(id>0) {
			return new FlightDetails(id,"AABB123","indigo","Airbus",100L,10,false);
		}
		else {
			return null;
		}
	}

	 public static void main(String[] args) {
		 FlightDetails  details=ProblemOptionalTest.showDetailsById(-100);
		 System.out.println(details.toString());
	}
	
}
