import java.io.*;
import java.net.*;
import java.util.*;

public class receiver {

    public static void main(String[] args) throws Exception {

        // Create server
        ServerSocket server = new ServerSocket(8080);

        System.out.println("Receiver: Waiting for sender...");

        // Accept sender connection
        Socket socket = server.accept();

        System.out.println("Receiver: Sender connected.");

        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        Scanner sc = new Scanner(System.in);

        int expectedFrame = 0;

        while (true) {

            // Receive frame number
            int frame = in.read();

            if (frame == -1)
                break;

            // End of transmission
            if (frame == 'E')
                break;

            // Receive data bit
            int bit = in.read();

            System.out.println("\nReceiver: Frame = " + frame);
            System.out.println("Receiver: Bit = " + (char) bit);
            System.out.println("Receiver: Expected Frame = "
                    + expectedFrame);

            // Ask user for ACK
            System.out.print("Enter ACK for Frame "
                    + frame + ": ");

            int ack = sc.nextInt();

            // Send ACK
            out.write(ack);
            out.flush();

            // Check ACK
            if (ack == expectedFrame) {

                System.out.println("Receiver: Correct ACK.");
                System.out.println("Receiver: Frame "
                        + frame + " accepted.");

                expectedFrame++;

            } else {

                System.out.println("Receiver: Wrong ACK.");
                System.out.println("Receiver: Frame rejected.");
            }
        }

        System.out.println("\nReceiver: Transmission completed.");

        socket.close();
        server.close();
        sc.close();
    }
}