import java.io.*;
import java.net.*;
import java.util.*;

public class receiver_arq {
    public static void main(String[] args) throws Exception {

        // Create server
        ServerSocket server = new ServerSocket(8080);

        System.out.println("Receiver: Waiting for sender...");

        // Accept sender connection
        Socket socket = server.accept();

        System.out.println("Receiver: Sender connected.");

        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        // Scanner for entering ACK
        Scanner sc = new Scanner(System.in);

        while (true) {

            // Receive data bit
            int bit = in.read();

            if (bit == -1)
                break;

            // End of transmission
            if (bit == 'E')
                break;

            // Receive sequence bit
            int seq = in.read();

            System.out.println("\nReceiver: Bit received = "
                    + (char) bit);

            System.out.println("Receiver: Sequence Bit = "
                    + (char) seq);

            // Ask user to enter ACK
            System.out.print("Enter ACK (0 or 1): ");
            int ack = sc.nextInt();

            // Send entered ACK to sender
            out.write('0' + ack);
            out.flush();

            // Display result
            if (ack == seq) {

                System.out.println("Receiver: Correct ACK.");
                System.out.println("Receiver: Bit accepted.");

            } else {

                System.out.println("Receiver: Wrong ACK.");
                System.out.println("Receiver: Bit will be retransmitted.");
            }
        }

        System.out.println("\nReceiver: Transmission completed.");

        socket.close();
        server.close();
        sc.close();
    }
}