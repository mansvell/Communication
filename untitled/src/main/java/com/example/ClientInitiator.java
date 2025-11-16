package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;


/**
 * Responsibility:
 *  - Runs in its own Java process (separate PID).
 *  - Connects to the responder via TCP.
 *  - Acts as the "initiator" player:
 *      * sends the first message,
 *      * for each response, sends a new message containing:
 *            receivedMessage + "-" + <sentCounter>
 *      * stops after it has sent 10 messages and received 10 responses.
 */
public class ClientInitiator {
    public static void main(String[] args) throws IOException {
        String host = "localhost";
        int port = 5000;

        try (Socket socket = new Socket(host, port); //client open a TCP Connexion to the server

             BufferedReader in = new BufferedReader( new InputStreamReader(socket.getInputStream())); //read a server msg
             PrintWriter out = new PrintWriter  (  socket.getOutputStream(), true)) { //write a msg of server

            System.out.println("[Player1] connected to " + host+ ":" + port);

            int send = 0;
            int received = 0;


            String msg = "Werkstudent"; //first message
            send++;
            System.out.println("("+send+")[Player1] send: " + msg);
            out.println(msg); //send the message to server

            String line;
            while ((line = in.readLine()) != null) {
                System.out.println("   [Player1] received: " + line);

                received++;

                if (send >= 10 && received >= 10) {
                    System.out.println("[Player1] stop condition reached (send="+ send + ", received=" +received + ")");
                    out.println("STOP");
                    break;
                }

                //build of next message
                String nextMsg =line + "-" + (send + 1); //concatenation
                send++;
                System.out.println("*******");
                System.out.println("("+send+")[Player1] send " + nextMsg);
                out.println(nextMsg);
            }

            System.out.println("Player1(Initiator) finished");
        }
    }
}
