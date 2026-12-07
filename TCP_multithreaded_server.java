import java.io.*;
import java.net.*;
import java.util.*;
public class TCP_multithreaded_server
{
 static Set<PrintWriter> clients =
Collections.synchronizedSet(new HashSet<>());
 public static void main(String[] args)
 {
 int port = 5006;
 try (ServerSocket serverSocket = new ServerSocket(port))
 {
 System.out.println("TCP MULTI-CLIENT CHAT");
 System.out.println("Server started on port " + port +
".");
 System.out.println("Waiting for clients...");
 while (true)
 {
 Socket socket = serverSocket.accept();
 System.out.println("Client connected: " +
socket.getInetAddress());
 new ClientHandler(socket).start();
 }
 }
 catch (IOException e)
 {
 System.out.println("Error: " + e.getMessage());
 }
 }
 static class ClientHandler extends Thread
 {
 private final Socket socket;
 private PrintWriter out;
 ClientHandler(Socket socket)
 {
 this.socket = socket;
 }
 public void run()
 {
 try (BufferedReader in = new BufferedReader(new
InputStreamReader(socket.getInputStream())))
 {
 out = new PrintWriter(socket.getOutputStream(),
true);
 clients.add(out);
 String message;
 while ((message = in.readLine()) != null)
 {
 System.out.println("Client: " + message);
 synchronized (clients)
 {
 for (PrintWriter client : clients)
 client.println(message);
 }
 }
 }
 catch (IOException e)
 {
 System.out.println("Client disconnected.");
 }
 finally
 {
 if (out != null)
 clients.remove(out);
 try
 {
 socket.close();
 }
 catch (IOException ignored)
 {
 }
 }
 }
 }
}
