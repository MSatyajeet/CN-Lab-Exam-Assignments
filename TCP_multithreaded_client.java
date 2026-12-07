import java.io.*;
 import java.net.*;
 import java.util.Scanner;
public class TCP_multithreaded_client
{
 public static void main(String[] args)
 {
 int port = 5006;
 try (Scanner sc = new Scanner(System.in))
 {
 System.out.print("Enter server IP (127.0.0.1 for same PC): ");
 String serverIP = sc.nextLine().trim();
 Socket socket = new Socket(serverIP, port);
 BufferedReader in = new BufferedReader(new
InputStreamReader(socket.getInputStream()));
 PrintWriter out = new
PrintWriter(socket.getOutputStream(), true);
 Thread receiver = new Thread(() ->
 {
 try
 {
 String message;
while ((message = in.readLine()) != null)
{
 System.out.println("\nReceived: " +
message);
 System.out.print("You: ");
 }
 }
 catch (IOException e)
 {
 System.out.println("\nDisconnected from server.");
 }
 });
 receiver.start();
 System.out.println("Connected to chat server.");
 System.out.println("Type messages below. Type 'exit' to quit.");
 while (true)
 {
 System.out.print("You: ");
 String message = sc.nextLine();
 if (message.equalsIgnoreCase("exit"))
 break;
 out.println(message);
 }
 socket.close();
 }
 catch (IOException e)
 {
 System.out.println("Error: " + e.getMessage());
 }
 }
}
