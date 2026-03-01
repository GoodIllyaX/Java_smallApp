package com.IllyaX;

public class Passenger {
	private int ticketID;
	private String surname;
	private int luggageAmount;
	private double luggageWeight;
	
	public Passenger(int ticketID, String surname, int luggageAmount, double luggageWeight) {
		this.ticketID = ticketID;
		this.surname = surname;
		this.luggageAmount = luggageAmount;
		this.luggageWeight = luggageWeight;
	}
	
	public int getTicketID() {
		return this.ticketID;
	}
	
	public void setTicketID(int tickedID) {
		this.ticketID = tickedID;
	}
	
	
	public String getSurname() {
		return this.surname;
	}
	
	public void setSurname(String surname) {
		this.surname = surname;
	}
	
	
	public int getLuggageAmount() {
		return this.luggageAmount;
	}
	
	public void setLuggageAmount(int luggageAmount) {
		this.luggageAmount = luggageAmount;
	}
	
	
	public double getLuggageWeight() {
		return this.luggageWeight;
	}
	
	public void setLuggageWeight(double luggageWeight) {
		this.luggageWeight = luggageWeight;
	}
	
	public String toString() {
		return("TicketID: " + this.ticketID + "; Passenger: " + this.surname + "; luggageAmount: " + this.luggageAmount + "; luggageWeight: " + this.luggageWeight);
	}
}
