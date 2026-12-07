import java.io.*;
import java.net.*;
public class DNSLookup {
 public static void main(String[] args) throws IOException {
 BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
 while (true) {
 System.out.println("\n========== DNS LOOKUP ==========");
 System.out.println("1. URL -> IP address");
 System.out.println("2. IP address -> URL");
 System.out.println("3. Exit");
 System.out.print("Enter your choice: ");
 String line = br.readLine();
 if (line == null) break;
 int choice;
 try {
 choice = Integer.parseInt(line.trim());
 } catch (NumberFormatException e) {
 System.out.println("Please enter 1, 2 or 3.");
 continue;
 }
 if (choice == 1) {
 System.out.print("Enter URL / hostname (e.g. www.google.com): ");
 forwardLookup(cleanHost(br.readLine()));
 } else if (choice == 2) {
 System.out.print("Enter IP address (e.g. 8.8.8.8): ");
 reverseLookup(br.readLine().trim());
 } else if (choice == 3) {
 System.out.println("Exiting...");
 break;
 } else {
 System.out.println("Invalid choice.");
 }
 }
 }
 // URL -> IP
 static void forwardLookup(String host) {
 if (host.isEmpty()) {
 System.out.println("Nothing entered.");
 return;
 }
 try {
 InetAddress[] addrs = InetAddress.getAllByName(host); // asks the DNS server
 System.out.println("\nHostname : " + host);
 for (InetAddress a : addrs) {
 String type = (a instanceof Inet4Address) ? "IPv4" : "IPv6";
 System.out.println("IP address : " + a.getHostAddress() + " (" + type + ")");
 }
 } catch (UnknownHostException e) {
 System.out.println("Could not resolve '" + host + "' (host not found or no DNS available).");
 }
 }
 // IP -> URL
 static void reverseLookup(String ip) {
 if (!isIpLiteral(ip)) {
 System.out.println("'" + ip + "' is not a valid IP address.");
 return;
 }
 try {
 InetAddress addr = InetAddress.getByName(ip); // IP literal: no DNS query yet
 String host = addr.getCanonicalHostName(); // sends the reverse (PTR) query
 System.out.println("\nIP address : " + addr.getHostAddress());
 if (host.equals(addr.getHostAddress()))
 System.out.println("Hostname : no PTR record found for this address");
 else
 System.out.println("Hostname : " + host);
 } catch (UnknownHostException e) {
 System.out.println("Invalid IP address.");
 }
 }
 // Accepts dotted IPv4 (0-255 per octet) or anything containing ':' as IPv6
 static boolean isIpLiteral(String s) {
 if (s.contains(":")) return s.matches("[0-9a-fA-F:.]+");
 String[] p = s.split("\\.");
 if (p.length != 4) return false;
 try {
 for (String x : p) {
 int v = Integer.parseInt(x);
 if (v < 0 || v > 255) return false;
 }
 } catch (NumberFormatException e) {
 return false;
 }
 return true;
 }
 // Strips "http://", any path and ":port" so a full URL can be pasted
 static String cleanHost(String s) {
 if (s == null) return "";
 s = s.trim().replaceFirst("^[a-zA-Z]+://", "");
 int slash = s.indexOf('/');
 if (slash >= 0) s = s.substring(0, slash);
 if (s.indexOf(':') >= 0 && s.indexOf(':') == s.lastIndexOf(':'))
 s = s.substring(0, s.indexOf(':'));
 return s;
 }
}
