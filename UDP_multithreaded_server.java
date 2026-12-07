import java.net.*;
import java.util.Scanner;
public class UDP_multithreaded_server {
 static final int PORT = 5006;
 public static void main(String[] args) throws Exception {
 Scanner sc = new Scanner(System.in);
 DatagramSocket socket = new DatagramSocket(PORT);
 System.out.println("UDP Chat Server started...");
 System.out.println("Waiting for messages...");
 // Store client address after first message
 final InetAddress[] clientAddress = new InetAddress[1];
 final int[] clientPort = new int[1];
 // Thread for receiving messages
 Thread receiveThread = new Thread(() -> {
 try {
 while (true) {
 byte[] buffer = new byte[4096];
 DatagramPacket packet =
 new DatagramPacket(buffer,
buffer.length);
 socket.receive(packet);
 clientAddress[0] = packet.getAddress();
clientPort[0] = packet.getPort();
 String message =
 new String(packet.getData(), 0,
packet.getLength());
 if (message.equalsIgnoreCase("exit")) {
 System.out.println("\nClient ended the chat.");
 break;
 }
 System.out.println("\nClient: " + message);
System.out.print("You: ");
 }
 } catch (Exception e) {
 System.out.println("Receive error: " +
e.getMessage());
 }
 });
 // Thread for sending messages
 Thread sendThread = new Thread(() -> {
 try {
 while (clientAddress[0] == null) {
 Thread.sleep(100);
 }
 while (true) {
 System.out.print("You: ");
String message = sc.nextLine();
 byte[] data = message.getBytes();
 DatagramPacket packet =
 new DatagramPacket(
 data,
data.length,
clientAddress[0],
clientPort[0]
 );
 socket.send(packet);
 if (message.equalsIgnoreCase("exit")) {
 System.out.println("Chat ended.");
break;
 }
 }
 } catch (Exception e) {
 System.out.println("Send error: " + e.getMessage());
 }
 });
 receiveThread.start();
 sendThread.start();
 sendThread.join();
 socket.close();
 sc.close();
 }
}
