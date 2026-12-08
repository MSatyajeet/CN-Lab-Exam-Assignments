import java.io.*;
import java.net.*;

public class GBNSender {

    public static void main(String[] args) throws Exception {

        DatagramSocket socket = new DatagramSocket();

        BufferedReader br =
                new BufferedReader(
                        new InputStreamReader(System.in)
                );

        InetAddress serverAddress =
                InetAddress.getByName("localhost");

        int serverPort = 3333;

        // Window size

        // Timeout = 5 seconds
        socket.setSoTimeout(5000);

        System.out.print("Enter binary message: ");
        String message = br.readLine();
        int n = 0;
        n = Integer.parseInt(br.readLine());
        int windowSize = (int)Math.pow(2, n) - 1;
        // Validate input
        if (!message.matches("[01]+")) {
            System.out.println(
                    "Please enter only 0 and 1."
            );
            return;
        }

        int base = 0;

        System.out.println(
                "\nStarting Go-Back-N ARQ..."
        );

        while (base < message.length()) {

            // Send all frames in current window
            int end =
                    Math.min(
                            base + windowSize,
                            message.length()
                    );

            System.out.println(
                    "\nSending window: " +
                            base + " to " + (end - 1)
            );

            for (int i = base; i < end; i++) {

                String frame =
                        i + ":" + message.charAt(i);

                byte[] sendData =
                        frame.getBytes();

                DatagramPacket sendPacket =
                        new DatagramPacket(
                                sendData,
                                sendData.length,
                                serverAddress,
                                serverPort
                        );

                socket.send(sendPacket);

                System.out.println(
                        "Sent Frame " + i +
                                " | Bit: " +
                                message.charAt(i)
                );
            }

            try {

                // Wait for ACK
                while (true) {

                    byte[] receiveData =
                            new byte[1024];

                    DatagramPacket receivePacket =
                            new DatagramPacket(
                                    receiveData,
                                    receiveData.length
                            );

                    System.out.println(
                            "Waiting for ACK..."
                    );

                    socket.receive(receivePacket);

                    String ack =
                            new String(
                                    receivePacket.getData(),
                                    0,
                                    receivePacket.getLength()
                            );

                    if (ack.startsWith("ACK")) {

                        int ackNumber =
                                Integer.parseInt(
                                        ack.substring(3)
                                );

                        System.out.println(
                                "ACK received: " +
                                        ackNumber
                        );

                        // Move base forward
                        if (ackNumber >= base) {

                            base =
                                    ackNumber + 1;

                            System.out.println(
                                    "Window base moved to: "
                                            + base
                            );

                        }

                        // All frames transmitted
                        if (base >= message.length()) {
                            break;
                        }
                    }
                }

            } catch (SocketTimeoutException e) {

                System.out.println(
                        "\nTimeout occurred!"
                );

                System.out.println(
                        "Going back to Frame " +
                                base
                );

                System.out.println(
                        "Retransmitting current window..."
                );

                // Loop repeats from base
                // Therefore all frames from
                // base onward are retransmitted
            }
        }

        System.out.println(
                "\nComplete message transmitted successfully!"
        );

        socket.close();
    }
}
