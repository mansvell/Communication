package com.example.players;

/**
 * Responsibility:
 *  - Creates two Player instances in the same JVM process
 *  - Marks one player as initiator
 *  - Starts their threads and kicks off the first message
 *  - finished after 10 messages sent
 */
public class MainProcessSame {
    public static void main(String[] args) throws InterruptedException {
        int maxMessages = 10;

        //building of 2player,
        Player player1 =new Player("Player-A", true, maxMessages);
        Player player2 = new Player("Player-B", false, maxMessages);


        Thread t1 = new Thread (player1);//building of Threads
        Thread t2 = new Thread (player2);
        t1.start(); //start of Thread
        t2.start();

        //Player1 send the First Message(Initiator)
        player1.sendMessage( player2, "Hallo");

        Thread.sleep(2000);

        player1.stop();
        player2.stop();

          //to wait for threads to finish
        t1.join();
        t2.join() ;

        System.out.println ("*** PROGRAM FINISHED ***") ;
    }
}
