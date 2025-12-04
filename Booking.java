package BusTicketBooking;

public class Booking {
private int bookingId;
private int busId;
private int seatNo;
private String passengerName;
private String phone;
private double fare;


public Booking(int bookingId, int busId, int seatNo, String passengerName, String phone, double fare) {
this.bookingId = bookingId; this.busId = busId; this.seatNo = seatNo; this.passengerName = passengerName; this.phone = phone; this.fare = fare;
}


public int getBookingId() { return bookingId; }
public int getBusId() { return busId; }
public int getSeatNo() { return seatNo; }
public String getPassengerName() { return passengerName; }
public String getPhone() { return phone; }
public double getFare() { return fare; }


public String serialize() {
	return bookingId + "|" + busId + "|" + seatNo + "|" + Utils.escape(passengerName) + "|" + Utils.escape(phone) + "|" + fare;
	}


	public static Booking deserialize(String line) {
	String[] p = line.split("\\|", 6);
	if (p.length < 6) return null;
	try {
	int bookingId = Integer.parseInt(p[0]);
	int busId = Integer.parseInt(p[1]);
	int seatNo = Integer.parseInt(p[2]);
	String name = Utils.unescape(p[3]);
	String phone = Utils.unescape(p[4]);
	double fare = Double.parseDouble(p[5]);
	return new Booking(bookingId, busId, seatNo, name, phone, fare);
	} catch (Exception e) { return null; }
	}
	}
