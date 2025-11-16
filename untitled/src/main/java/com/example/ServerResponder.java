package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;


/**
 * Responsibility:
 *  - Runs in its own Java process (separate PID)
 *  - Listens on a TCP port and acts as the "responder" player.
 *  - For every received message(except STOP), it sends back:
 *        receivedMessage + "-" + <localSentCounter>
 *  To Start the programs with shell Script (run.sh)
 */
public class ServerResponder {
    public static void main(String[] args) throws IOException {
        int port = 5000;
        System.out.println("[Player2] listening on port " + port );

        try (ServerSocket serverSocket =new ServerSocket(port);
             Socket socket=  serverSocket.accept();

             BufferedReader in = new BufferedReader ( new InputStreamReader(  socket.getInputStream()));
             PrintWriter out =new PrintWriter (socket.getOutputStream(), true)) {

            System.out.println("[Player2]: client connected");

            int sentCounter = 0 ;
            String line;

            while ((line = in.readLine()) != null) {
                if ("STOP".equals(line)) {
                    System.out.println(".     [Player2] received STOP  .");
                    break;
                }

                System.out.println("   [Player2] received: " + line);


                sentCounter++;
                String response = line + "-" + sentCounter;
                System.out.println("("+sentCounter+")[Player2] send: " + response);

                out.println(response);// next message to send

            }

            System.out.println("*** PROGRAM FINISHED ***");
        }
    }
}
