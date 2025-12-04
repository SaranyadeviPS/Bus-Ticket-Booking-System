package BusTicketBooking;

import java.util.*;
import java.util.stream.*;


public class Bus {
private int id;
private String name;
private String from;
private String to;
private double fare;
private int rows;
private int cols;
private boolean[] seats; // true if booked


public Bus(int id, String name, String from, String to, double fare, int rows, int cols) {
this.id = id; this.name = name; this.from = from; this.to = to; this.fare = fare; this.rows = rows; this.cols = cols;
this.seats = new boolean[rows * cols + 1]; // 1-based seat numbers
}

// For loading from datastore
public Bus(int id, String name, String from, String to, double fare, int rows, int cols, boolean[] seats) {
this(id, name, from, to, fare, rows, cols);
if (seats != null && seats.length == this.seats.length) this.seats = seats;
}


public int getId() { return id; }
public String getName() { return name; }
public String getFrom() { return from; }
public String getTo() { return to; }
public double getFare() { return fare; }
public int totalSeats() { return rows * cols; }


public boolean isValidSeatNumber(int s) { return s>=1 && s<=rows*cols; }


public boolean isSeatBooked(int s) { if (!isValidSeatNumber(s)) return false; return seats[s]; }
public void bookSeat(int s) { if (isValidSeatNumber(s)) seats[s] = true; }
public void freeSeat(int s) { if (isValidSeatNumber(s)) seats[s] = false; }


public void printSeatMap() {
System.out.println("Seat map for bus " + name + " (Booked = X)");
for (int r = 0; r < rows; r++) {
for (int c = 1; c <= cols; c++) {
int s = r * cols + c;
System.out.print(String.format("%3d%s", s, seats[s] ? "X" : " "));
}
System.out.println();
}
}


// serialize to string for storage
public String serialize() {
StringBuilder sb = new StringBuilder();
sb.append(id).append("|")
.append(Utils.escape(name)).append("|")
.append(Utils.escape(from)).append("|")
.append(Utils.escape(to)).append("|")
.append(fare).append("|")
.append(rows).append("|")
.append(cols).append("|");
for (int i = 1; i <= rows*cols; i++) sb.append(seats[i] ? '1' : '0');
return sb.toString();
}


public static Bus deserialize(String line) {
// id|name|from|to|fare|rows|cols|seatmap
String[] parts = line.split("\\|", 8);
if (parts.length < 8) return null;
try {
int id = Integer.parseInt(parts[0]);
String name = Utils.unescape(parts[1]);
String from = Utils.unescape(parts[2]);
String to = Utils.unescape(parts[3]);
double fare = Double.parseDouble(parts[4]);
int rows = Integer.parseInt(parts[5]);
int cols = Integer.parseInt(parts[6]);
String map = parts[7];
boolean[] seats = new boolean[rows*cols + 1];
for (int i = 1; i <= rows*cols && i-1 < map.length(); i++) seats[i] = (map.charAt(i-1) == '1');
return new Bus(id, name, from, to, fare, rows, cols, seats);
} catch (Exception e) {
return null;
}
}
}
