package BusTicketBooking;

import java.util.*;


public class Utils {
public static String escape(String s) {
if (s == null) return "";
return s.replace("\\", "\\\\").replace("|", "\\|");
}
public static String unescape(String s) {
if (s == null) return "";
return s.replace("\\|", "|").replace("\\\\", "\\");
}


public static int readInt(Scanner sc, String prompt) {
while (true) {
System.out.print(prompt);
String line = sc.nextLine().trim();
try { return Integer.parseInt(line); } catch (NumberFormatException e) { System.out.println("Please enter a valid number."); }
}
}
}