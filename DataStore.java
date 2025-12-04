package BusTicketBooking;

import java.io.*;
import java.util.*;


public class DataStore {
private List<Bus> buses = new ArrayList<>();
private List<Booking> bookings = new ArrayList<>();
private final String busesFile = "buses.txt";
private final String bookingsFile = "bookings.txt";
private int nextBusId = 1;
private int nextBookingId = 1;


public List<Bus> getBuses() { return buses; }
public List<Booking> getBookings() { return bookings; }


public void loadData() {
loadBuses();
loadBookings();
if (buses.isEmpty()) createSampleBuses();
}


private void createSampleBuses() {
Bus b1 = new Bus(nextBusId++, "Express A", "CityX", "CityY", 250.0, 5, 4);
Bus b2 = new Bus(nextBusId++, "Comfort B", "CityZ", "CityX", 300.0, 6, 4);
buses.add(b1); buses.add(b2);
saveBuses();
}

private void loadBuses() {
buses.clear();
File f = new File(busesFile);
if (!f.exists()) return;
try (BufferedReader br = new BufferedReader(new FileReader(f))) {
String line;
while ((line = br.readLine()) != null) {
Bus b = Bus.deserialize(line);
if (b != null) {
buses.add(b);
nextBusId = Math.max(nextBusId, b.getId() + 1);
}
}
} catch (IOException e) { System.out.println("Failed to load buses: " + e.getMessage()); }
}


private void loadBookings() {
bookings.clear();
File f = new File(bookingsFile);
if (!f.exists()) return;
try (BufferedReader br = new BufferedReader(new FileReader(f))) {
String line;
while ((line = br.readLine()) != null) {
Booking bk = Booking.deserialize(line);
if (bk != null) {
bookings.add(bk);
nextBookingId = Math.max(nextBookingId, bk.getBookingId() + 1);
// ensure seat marked
Bus b = findBusById(bk.getBusId());
if (b != null) b.bookSeat(bk.getSeatNo());
}
}
} catch (IOException e) { System.out.println("Failed to load bookings: " + e.getMessage()); }
}
public void saveData() {
saveBuses(); saveBookings();
}


private void saveBuses() {
try (PrintWriter pw = new PrintWriter(new FileWriter(busesFile))) {
for (Bus b : buses) pw.println(b.serialize());
} catch (IOException e) { System.out.println("Failed to save buses: " + e.getMessage()); }
}


private void saveBookings() {
try (PrintWriter pw = new PrintWriter(new FileWriter(bookingsFile))) {
for (Booking bk : bookings) pw.println(bk.serialize());
} catch (IOException e) { System.out.println("Failed to save bookings: " + e.getMessage()); }
}


public Bus findBusById(int id) {
for (Bus b : buses) if (b.getId() == id) return b;
return null;
}


public Booking findBookingById(int id) {
for (Booking bk : bookings) if (bk.getBookingId() == id) return bk;
return null;
}

public List<Booking> findBookingsByPhone(String phone) {
List<Booking> out = new ArrayList<>();
for (Booking bk : bookings) if (bk.getPhone().equals(phone)) out.add(bk);
return out;
}


public void addBooking(Booking bk) {
bookings.add(bk);
nextBookingId = Math.max(nextBookingId, bk.getBookingId() + 1);
saveBookings(); // quick persist
}


public void removeBooking(int bookingId) {
bookings.removeIf(bk -> bk.getBookingId() == bookingId);
saveBookings();
}


public int generateBookingId() { return nextBookingId++; }
}