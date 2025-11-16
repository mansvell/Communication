package com.example.players;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;


/**
 * Responsibility:
 *  - Represents a player that can send and receive messages.
 *  -Each Player:
 *      * has a name,
 *      * has an inbox (queue) for incoming messages,
 *      * counts how many messages it has sent,
 *      * optionally can be the "initiator" with a stop condition.
 *
 * Behavior:
 *  - When a player receives a message (normal message),
 *    it sends back a new message whose content is:
 *        receivedContent + "-" + <this player's sent counter>
 *  - The initiator stops the conversation after it has sent
 *    and received a configured number of messages.
 */
public class Player implements Runnable{
    private String name;
    private final boolean initiator;
    private final int maxMessages;
    private int receivCounter= 0;

    private final BlockingQueue<Message> inbox = new LinkedBlockingQueue<>();  //(Briefkasten)

    private final AtomicInteger sendCounter = new AtomicInteger(0);// wie viel der Player gesendet hat

    private volatile boolean running = true;

    public Player(String name, boolean initiator, int maxMessages) {
        this.name= name;
        this.initiator  = initiator;
        this.maxMessages = maxMessages;
    }

    public String getName() {
        return name;
    }
    public void receiveMessage(Message message) {
        inbox.offer(message); // with offer() we can add a message in the BlockingQueue of Player
    }

    public void sendMessage(Player target, String content) {
        int current  =sendCounter.incrementAndGet(); //wird durch Thread gelesen,inkrementiert und angezeigt

        System.out.printf("("+current+")["+name+"] send a message to "+target.getName()+": "+content +"\n");

        target.receiveMessage(new Message(content, this));
    }

    public void stop() {
        running = false;
        //when we want to stop the player ,we send him a special sstopp
        inbox.offer(new Message("SSTOPP", this));
    }


    @Override
    public void run() {
        try {
            while (running) {// we need always a message to execute the content of while-condition

                Message message = inbox.take(); //sperre solange die Schlange(message) leer ist
                if ("SSTOPP".equals(message.getContent())) {
                    break;
                }

                System.out.printf("  ["+name+"] receive a meassge from "+message.getSender().getName()+": "+message.getContent()+"\n");

                if (initiator) {//The initiator count how many responses he has received

                    receivCounter++;
                    System.out.println("-------------");
                }

                //we check the stop-condition every round
                if (initiator && sendCounter.get() >= maxMessages && receivCounter >= maxMessages) {

                    System.out.printf("["+name+"] reached stop condition (sent="+sendCounter.get()+", received="+receivCounter+")\n");
                    break;
                }

                      //building the next response message 1...10
                int currentSent = sendCounter.get() + 1;
                String newContent = message.getContent() + "-" + currentSent;

                sendMessage(message.getSender(), newContent);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
              System.out.printf("["+name+"] interrupted.\n");
        }

        System.out.printf("["+name+"] stopped\n" );
    }


}
