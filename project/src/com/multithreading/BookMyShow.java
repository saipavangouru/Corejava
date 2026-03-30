package com.multithreading;
class BookMySeats{
	int totalTickets=15;
	synchronized void bookMySeat(int seats) {
		if(seats<=totalTickets) {
			System.out.println("Tickets Booked Succesfully: "+seats);
			totalTickets-=seats;
			System.out.println("Remaining Tickets Availabe: "+totalTickets);
		}
		else {
			System.out.println("Tickets have been sold out");
			System.out.println("The Available Tickets are: "+totalTickets);
		}
		
	}
}
public class BookMyShow extends Thread {
	static BookMySeats bookMySeats;
	int seats;
	@Override
	public void run() {
		bookMySeats.bookMySeat(seats);
	}

	public static void main(String[] args) {
		bookMySeats=new BookMySeats();
		BookMyShow b1=new BookMyShow();
		b1.seats=5;
		b1.start();
		
		BookMyShow b2=new BookMyShow();
		b2.seats=8;
		b2.start();
		
		BookMyShow b3=new BookMyShow();
		b3.seats=5;
		b3.start();
		
		

	}

}
