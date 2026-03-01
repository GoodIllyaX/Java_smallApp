package com.IllyaX;

public class Sorter {
	public static void sortByluggageWeight(Passenger[] passengers) { // passengers massive
		for (int times = 0; times < passengers.length; times++) {
			for (int i = 1; i < passengers.length; i++) {
				if (passengers[i-1].getLuggageWeight() > passengers[i].getLuggageWeight()) { // getTickedID G&S
					Passenger temp = passengers[i-1];
					passengers[i-1] = passengers[i];
					passengers[i] = temp;
				}
			}
		}
		
	}
	
	
	public static void sortByTicketID(Passenger[] passengers) { // passengers massive
		for (int times = 0; times < passengers.length; times++) {
			for (int i = 1; i < passengers.length; i++) {
				if (passengers[i-1].getTicketID() > passengers[i].getTicketID()) { // getTickedID G&S
					Passenger temp = passengers[i-1];
					passengers[i-1] = passengers[i];
					passengers[i] = temp;
				}
			}
		}
		
	}
}
