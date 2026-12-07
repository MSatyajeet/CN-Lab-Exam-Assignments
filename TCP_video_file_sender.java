import java.io.*;
import java.net.*;
import java.util.Scanner;
public class TCP_video_file_sender {
public static void main(String[] args) throws Exception {
Scanner sc = new Scanner(System.in);
System.out.print("Enter receiver IP (127.0.0.1 for same PC): ");
String ip = sc.nextLine();
System.out.print("Enter video file path: ");
File video = new File(sc.nextLine());
if (!video.isFile()) {
System.out.println("Video file not found.");
sc.close();
return;
}
Socket socket = new Socket(ip, 5000);
DataOutputStream out = new DataOutputStream(
socket.getOutputStream());
FileInputStream file = new FileInputStream(video);
out.writeUTF(video.getName());
out.writeLong(video.length());
byte[] buffer = new byte[4096];
int n;
while ((n = file.read(buffer)) != -1) {
out.write(buffer, 0, n);
}
out.flush();
System.out.println("Video file sent successfully.");
file.close();
socket.close();
sc.close();
}
}