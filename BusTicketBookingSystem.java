package BusTicketBooking;

import java.util.*;
import java.io.*;


public class BusTicketBookingSystem {
private static Scanner sc = new Scanner(System.in);
private static DataStore ds = new DataStore();


public static void main(String[] args) {
System.out.println("=== Bus Ticket Booking System ===");
ds.loadData();


while (true) {
showMenu();
int choice = Utils.readInt(sc, "Enter choice: ");
switch (choice) {
case 1: listBuses(); break;
case 2: viewSeats(); break;
case 3: bookSeat(); break;
case 4: cancelBooking(); break;
case 5: viewBookingsByPhone(); break;
case 6: ds.saveData(); System.out.println("Data saved. Exiting..."); return;
default: System.out.println("Invalid choice, try again.");
}
}
}


private static void showMenu() {
System.out.println();
System.out.println("1. List available buses");
System.out.println("2. View seats for a bus");
System.out.println("3. Book a seat");
System.out.println("4. Cancel booking");
System.out.println("5. View my bookings (by phone)");
System.out.println("6. Save & Exit");
}


private static void listBuses() {
List<Bus> buses = ds.getBuses();
if (buses.isEmpty()) {
System.out.println("No buses available.");
return;
}
System.out.println("Available buses:");
for (Bus b : buses) {
System.out.printf("%d) %s - %s -> %s | Fare: %.2f | Seats: %d\n", b.getId(), b.getName(), b.getFrom(), b.getTo(), b.getFare(), b.totalSeats());
}
}


private static Bus selectBus() {
listBuses();
int id = Utils.readInt(sc, "Enter bus id: ");
Bus b = ds.findBusById(id);
if (b == null) System.out.println("Bus not found.");
return b;
}


private static void viewSeats() {
Bus b = selectBus();
if (b == null) return;
b.printSeatMap();
}


private static void bookSeat() {
Bus b = selectBus();
if (b == null) return;
b.printSeatMap();
int seatNo = Utils.readInt(sc, "Enter seat number to book: ");
if (!b.isValidSeatNumber(seatNo)) {
System.out.println("Invalid seat number.");
return;
}
if (b.isSeatBooked(seatNo)) {
System.out.println("Seat already booked.");
return;
}
System.out.print("Enter passenger name: ");
String name = sc.nextLine().trim();
System.out.print("Enter phone number: ");
String phone = sc.nextLine().trim();
Booking booking = new Booking(ds.generateBookingId(), b.getId(), seatNo, name, phone, b.getFare());
ds.addBooking(booking);
b.bookSeat(seatNo);
System.out.println("Booking successful. Booking ID: " + booking.getBookingId());
}


private static void cancelBooking() {
int bookingId = Utils.readInt(sc, "Enter booking id to cancel: ");
Booking bk = ds.findBookingById(bookingId);
if (bk == null) { System.out.println("Booking not found."); return; }
Bus b = ds.findBusById(bk.getBusId());
if (b != null) b.freeSeat(bk.getSeatNo());
ds.removeBooking(bookingId);
System.out.println("Booking canceled.");
}


private static void viewBookingsByPhone() {
System.out.print("Enter phone number: ");
String phone = sc.nextLine().trim();
List<Booking> list = ds.findBookingsByPhone(phone);
if (list.isEmpty()) { System.out.println("No bookings for this phone number."); return; }
System.out.println("Your bookings:");
for (Booking bk : list) {
Bus b = ds.findBusById(bk.getBusId());
System.out.printf("Booking ID: %d | Bus: %s (%s->%s) | Seat: %d | Name: %s | Fare: %.2f\n",
bk.getBookingId(), b==null?"(deleted)":b.getName(), b==null?"":""+b.getFrom(), b==null?"":""+b.getTo(), bk.getSeatNo(), bk.getPassengerName(), bk.getFare());
}
}
}