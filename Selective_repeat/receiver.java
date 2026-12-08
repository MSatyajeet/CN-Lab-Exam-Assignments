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

            System.out.println("\n------------------------------------");
            System.out.println("Receiver: Frame received = " + frame);
            System.out.println("Receiver: Bit = " + (char) bit);
            System.out.println("------------------------------------");

            // Ask user for ACK
            System.out.print("Enter ACK for Frame "
                    + frame + " (enter -1 for no ACK): ");

            int ack = sc.nextInt();

            if (ack == -1) {

                // No ACK / simulate lost frame
                System.out.println("Receiver: No ACK sent.");
                System.out.println("Receiver: Frame "
                        + frame + " will be retransmitted.");

            } else {

                // Send ACK
                out.write(ack);
                out.flush();

                if (ack == frame) {

                    System.out.println("Receiver: Correct ACK sent for Frame "
                            + frame);

                    System.out.println("Receiver: Frame "
                            + frame + " accepted.");

                } else {

                    System.out.println("Receiver: Wrong ACK sent.");
                }
            }
        }

        System.out.println("\n====================================");
        System.out.println("Receiver: Transmission completed.");
        System.out.println("====================================");

        socket.close();
        server.close();
        sc.close();
    }
}