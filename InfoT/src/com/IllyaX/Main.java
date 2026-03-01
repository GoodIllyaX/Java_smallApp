package com.IllyaX;

public class Main {

	public static void main(String[] args) {
		//Passenger test = new Passenger(1, "Illya",2, 20.5);
		
		Passenger[] passengers = {
				new Passenger(1, "Zahar",2, 30),
				new Passenger(3, "Mikhailo",1, 20),
				
				new Passenger(4, "Bohdan",3, 40),
				new Passenger(10, "Ihor",8, 60.7),
				
				new Passenger(7, "Artem",1, 30),
				new Passenger(45, "Alan",3, 40.78),
				
				new Passenger(9, "Illya",2, 16.8),
				new Passenger(100, "Yan",4, 60),
				
				new Passenger(4, "Viktor",1, 10),
				new Passenger(10, "Yaruna",2, 20),
				
		};
		
		View.printAllPassenger(passengers);
		System.out.println();
		Controller.doAllStuff(passengers);
		
		View.printAllPassenger(passengers);
	}

}
