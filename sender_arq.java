import java.io.*;
import java.net.*;

public class sender_arq {
    public static void main(String[] args) throws Exception {

        // Hardcoded data bits
        String data = "101101";

        // Connect to receiver
        Socket socket = new Socket("127.0.0.1", 8080);

        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        int sequenceBit = 0;

        System.out.println("Sender started.");
        System.out.println("Data bits: " + data);

        // Send each bit
        for (int i = 0; i < data.length(); i++) {

            boolean received = false;

            while (!received) {

                // Display sending information
                System.out.println("\nSender: Sending Bit = "
                        + data.charAt(i)
                        + " | Sequence Bit = "
                        + sequenceBit);

                // Send data bit
                out.write(data.charAt(i));

                // Send sequence bit
                out.write('0' + sequenceBit);

                out.flush();

                // Wait for ACK
                int ack = in.read();

                // Check ACK
                if (ack == '0' + sequenceBit) {

                    System.out.println("Sender: Correct ACK "
                            + (char) ack + " received.");

                    System.out.println("Sender: Bit "
                            + data.charAt(i)
                            + " successfully received.");

                    received = true;

                } else {

                    System.out.println("Sender: Wrong ACK received.");
                    System.out.println("Sender: Retransmitting Bit...");
                }
            }

            // Change sequence bit
            sequenceBit = 1 - sequenceBit;
        }

        // Tell receiver that transmission is complete
        out.write('E');
        out.flush();

        System.out.println("\nSender: All bits transmitted successfully.");

        socket.close();
    }
}