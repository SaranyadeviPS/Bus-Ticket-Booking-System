package BusTicketBooking;

public class Seat {
	
		private int number;
		private boolean booked;


		public Seat(int number) { this.number = number; this.booked = false; }
		public int getNumber() { return number; }
		public boolean isBooked() { return booked; }
		public void setBooked(boolean b) { this.booked = b; }
		}



