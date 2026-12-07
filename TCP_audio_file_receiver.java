import java.io.*;
import java.net.*;
public class TCP_audio_file_receiver {
public static void main(String[] args) throws Exception {
ServerSocket server = new ServerSocket(5000);
System.out.println("Waiting for audio file...");
Socket socket = server.accept();
DataInputStream in = new DataInputStream(
socket.getInputStream());
String fileName = in.readUTF();
long size = in.readLong();
FileOutputStream file = new FileOutputStream(
"received_" + fileName);
byte[] buffer = new byte[4096];
long remaining = size;
while (remaining > 0) {
int n = in.read(buffer, 0,
(int) Math.min(buffer.length, remaining));
if (n == -1)
throw new EOFException("Transfer interrupted");
file.write(buffer, 0, n);
remaining -= n;
}
file.close();
System.out.println("Audio received: received_" + fileName);
socket.close();
server.close();
}
}

