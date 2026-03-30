package com.oops;

public class TicketBooking {

	public static void main(String[] args) {
		TravelAgency t = new TravelAgency();
		t.bookTicket("Hyderabad", "Bangalore");
		t.bookTicket("Chennai", "Mumbai", "flight");
		t.bookTicket("Hyderabad", "Delhi", "flight", 5);
	}
}

class TravelAgency {

	void bookTicket(String Source, String Destination) {
		System.out.println("Booking Ticket from " + Source + " to " + Destination);
		System.out.println("Mode Of travel: Train(default)");
		System.out.println("No Of Passengers: 1");
		System.out.println("Ticket Booked Successfully!!\n");
	}

	void bookTicket(String Source, String Destination, String Mode) {
		System.out.println("Booking Ticket from " + Source + " to " + Destination);
		System.out.println("Mode Of travel:" + Mode);
		System.out.println("No Of Passengers: 1");
		System.out.println("Ticket Booked Successfully!!\n");
	}

	void bookTicket(String Source, String Destination, String Mode, int passengers) {
		System.out.println("Booking Ticket from " + Source + " to " + Destination);
		System.out.println("Mode Of travel:" + Mode);
		System.out.println("No Of Passengers:" + passengers);
		System.out.println("Ticket Booked Successfully!!");
	}

}
