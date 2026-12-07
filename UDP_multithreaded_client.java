import java.net.*;
import java.util.Scanner;
public class UDP_multithreaded_client{
 static final int PORT = 5006;
 public static void main(String[] args) throws Exception {
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter receiver IP (127.0.0.1 for same PC): ");
 String receiverIP = sc.nextLine().trim();
 InetAddress receiver = InetAddress.getByName(receiverIP);
 DatagramSocket socket = new DatagramSocket();
 // Thread for receiving messages
 Thread receiveThread = new Thread(() -> {
 try {
 byte[] buffer = new byte[4096];
 while (true) {
 DatagramPacket packet =
 new DatagramPacket(buffer,
buffer.length);
 socket.receive(packet);
 String message =
 new String(packet.getData(), 0,
packet.getLength());
 if (message.equalsIgnoreCase("exit")) {
 System.out.println("\nChat ended by receiver.");
 break;
 }
 System.out.println("\nReceiver: " + message);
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
 while (true) {
 System.out.print("You: ");
String message = sc.nextLine();
 byte[] data = message.getBytes();
 DatagramPacket packet =
 new DatagramPacket(
 data,
data.length,
receiver,
PORT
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