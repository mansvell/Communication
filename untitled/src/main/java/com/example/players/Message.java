package com.example.players;

/**
 * Responsibility:
 * Represents a message exchanged between two Player instances.
 * It only stores the textual content and the sender of the message
 */
public class Message {

    private final String content;
    private final Player sender;
    public Message(String content, Player sender) {
        this.content = content;
        this.sender = sender;
    }

    public String getContent() {
        return content;
    }

    public Player getSender() { return sender; }
    /*we don't need here Setter */

    public String toString() {
        return "Message: [" +
                "Content ='" + content + '\'' +
                ", Sender=" + sender.getName() +
                ']';
    }
}
