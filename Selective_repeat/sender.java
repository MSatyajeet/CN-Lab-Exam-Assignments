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

        // ACK status for every frame
        boolean[] acknowledged = new boolean[totalFrames];

        // Start of current window
        int base = 0;

        System.out.println("\n====================================");
        System.out.println("Sender started.");
        System.out.println("Data bits: " + data);
        System.out.println("Window Size: " + windowSize);
        System.out.println("====================================");

        // Continue until all frames are acknowledged
        while (base < totalFrames) {

            int end = Math.min(
                    base + windowSize,
                    totalFrames
            );

            System.out.println("\n====================================");
            System.out.println("Current Window: "
                    + base + " to " + (end - 1));
            System.out.println("====================================");

            /*
             * Send all unacknowledged frames
             * in the current window
             */
            for (int i = base; i < end; i++) {

                if (!acknowledged[i]) {

                    System.out.println(
                            "Sender: Sending Frame "
                            + i
                            + " | Bit = "
                            + data.charAt(i)
                    );

                    // Send frame number
                    out.write(i);

                    // Send data bit
                    out.write(data.charAt(i));

                    out.flush();
                }
            }

            /*
             * Receive ACKs
             */
            int ackCount = 0;

            for (int i = base; i < end; i++) {

                if (acknowledged[i])
                    continue;

                int ack = in.read();

                if (ack == -1) {

                    System.out.println("Connection closed.");
                    return;
                }

                System.out.println(
                        "\nSender: ACK received = "
                        + ack
                );

                // Check whether ACK belongs to current window
                if (ack >= base && ack < end) {

                    acknowledged[ack] = true;

                    System.out.println(
                            "Sender: Frame "
                            + ack
                            + " acknowledged."
                    );

                    ackCount++;

                } else {

                    System.out.println(
                            "Sender: Invalid ACK received."
                    );
                }
            }

            /*
             * Slide the window.
             *
             * Move base forward only when the earliest
             * unacknowledged frame has been acknowledged.
             */
            while (base < totalFrames
                    && acknowledged[base]) {

                base++;
            }

            System.out.println("\nSender: Window slides.");

            if (base < totalFrames) {

                System.out.println(
                        "Sender: New Window = "
                        + base
                        + " to "
                        + Math.min(
                                base + windowSize - 1,
                                totalFrames - 1
                        )
                );
            }
        }

        // Tell receiver transmission is complete
        out.write('E');
        out.flush();

        System.out.println("\n====================================");
        System.out.println(
                "Sender: All frames transmitted successfully."
        );
        System.out.println("====================================");

        socket.close();
        sc.close();
    }
}