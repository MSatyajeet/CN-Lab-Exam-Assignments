import java.io.*;
import java.net.*;
import java.util.*;

public class sender {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        // Input data
        System.out.print("Enter data bits: ");
        String data = sc.nextLine();

        // Input window size
        System.out.print("Enter Window Size: ");
        int windowSize = sc.nextInt();

        // Connect to receiver
        Socket socket = new Socket("127.0.0.1", 8080);

        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        int totalFrames = data.length();

        int base = 0;

        System.out.println("\nSender started.");
        System.out.println("Data bits: " + data);
        System.out.println("Window Size: " + windowSize);

        // Continue until all frames are transmitted
        while (base < totalFrames) {

            int end = Math.min(base + windowSize, totalFrames);

            System.out.println("\n====================================");
            System.out.println("Current Window: "
                    + base + " to " + (end - 1));
            System.out.println("====================================");

            /*
             * Send all frames in current window
             */
            for (int i = base; i < end; i++) {

                System.out.println("Sender: Sending Frame "
                        + i
                        + " | Bit = "
                        + data.charAt(i));

                // Send frame number
                out.write(i);

                // Send data bit
                out.write(data.charAt(i));

                out.flush();
            }

            /*
             * Receive ACKs
             */
            boolean windowSuccessful = true;

            for (int i = base; i < end; i++) {

                int ack = in.read();

                if (ack == -1) {
                    System.out.println("Connection closed.");
                    return;
                }

                System.out.println("\nSender: ACK received = "
                        + ack);

                if (ack == i) {

                    System.out.println("Sender: Correct ACK for Frame "
                            + i);

                } else {

                    System.out.println("Sender: Wrong ACK.");
                    System.out.println("Sender: Expected ACK = "
                            + i);

                    System.out.println(
                            "Sender: Go-Back-N retransmission required."
                    );

                    // Move base to failed frame
                    base = i;

                    windowSuccessful = false;

                    break;
                }
            }

            /*
             * If all ACKs were correct,
             * slide the window
             */
            if (windowSuccessful) {

                base = end;

                System.out.println("\nSender: All ACKs received.");

                System.out.println("Sender: Window slides forward.");

                if (base < totalFrames) {

                    System.out.println("Sender: New Window = "
                            + base + " to "
                            + Math.min(
                                    base + windowSize - 1,
                                    totalFrames - 1));
                }
            }
        }

        // Tell receiver transmission is complete
        out.write('E');
        out.flush();

        System.out.println("\n====================================");
        System.out.println("Sender: All frames transmitted successfully.");
        System.out.println("====================================");

        socket.close();
        sc.close();
    }
}