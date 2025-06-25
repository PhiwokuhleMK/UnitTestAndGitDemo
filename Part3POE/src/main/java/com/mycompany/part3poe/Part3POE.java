/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.part3poe;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.*;

/**
 *
 * @author lab_services_student
 */
public class Part3POE {
                            // Arrays to store message data
    static ArrayList<Message> sentMessages = new ArrayList<>();
    static ArrayList<String> disregardedMessages = new ArrayList<>();
    static ArrayList<String> storedMessages = new ArrayList<>();
    static ArrayList<String> messageHashes = new ArrayList<>();
    static ArrayList<String> messageIDs = new ArrayList<>();
    

    public static void main(String[] args) {
          JOptionPane.showMessageDialog(null, "Welcome to QuickChat", "QUICKCHAT APP", 1);
    while (true) {
      String[] options = { "Send Messages", "Show stored Messages", "Manage Sent Messages", "Quit" };
      int choice = JOptionPane.showOptionDialog(null, "Choose an option:", "QuickChat Menu",-1,1, null, (Object[])options, options[0]);
      if (choice == 0) {
        sendMessages();
        continue;
      } 
      if (choice == 1) {
        showStoredMessages();
        continue;
      } 
      if (choice == 2) {
        manageSentMessages();
        continue;
      } 
      if (choice == 3 || choice == -1) {
        JOptionPane.showMessageDialog(null, "Goodbye:)");
        System.exit(0);
      } 
    } 
  }
      private static void sendMessages() {
    int count = 0;
    while (true) {
      String input = JOptionPane.showInputDialog("How many messages would you like to send?");
      if (input == null)
        return; 
      try {
        count = Integer.parseInt(input);
        if (count > 0)
          break; 
        JOptionPane.showMessageDialog(null, "Please enter a number greater than 0.");
      } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Invalid number. Try again.");
      } 
    } 
    for (int i = 0; i < count; i++) {
      String messageID = generateMessageID();
      messageIDs.add(messageID);
      String recipient = "";
      while (true) {
        recipient = JOptionPane.showInputDialog("Enter recipient number (must start with +27 or 0):");
        if (recipient == null)
          return; 
        if (recipient.matches("^(\\+27|0)[6-8][0-9]{8}$"))
          break; 
        JOptionPane.showMessageDialog(null, "Invalid number. It must start with (+27 or 0).");
      } 
      String messageText = "";
      while (true) {
        messageText = JOptionPane.showInputDialog("Enter your message (max 250 characters):");
        if (messageText == null)
          return; 
        if (messageText.length() <= 250 && !messageText.trim().isEmpty()) {
          JOptionPane.showMessageDialog(null, "Message recorded");
          break;
        } 
        JOptionPane.showMessageDialog(null, "Enter a message of less than 250 characters.");
      } 
      
       String hash = generateMessageHash(messageID, i, messageText);
            messageHashes.add(hash);
      
      Message msg = new Message(messageID, recipient, messageText, hash);
      
      JOptionPane.showMessageDialog(null, "Message ID: " + messageID + "\nRecipient: " + recipient + "\nHash: " + hash);
      
      String[] actions = { "Send message", "Store message to send later", "Disregard message" };
      
      int action = JOptionPane.showOptionDialog(null, "What would you like to do with this message?", "Choose Action", -1, 3, null, (Object[])actions, actions[0]);
      switch (action) {
        case 0:
          sentMessages.add(msg);
          JOptionPane.showMessageDialog(null, "Message successfully sent.");
          break;
        case 1:
          storedMessages.add(msg.toString());
          JOptionPane.showMessageDialog(null, "Message successfully stored.");
          break;
        case 2:
          disregardedMessages.add(msg.toString());
          JOptionPane.showMessageDialog(null, "Message deleted.");
          break;
        default:
          return;
      } 
    } 
  }   
private static void showStoredMessages() {
    if (storedMessages.isEmpty()) {
      JOptionPane.showMessageDialog(null, "No stored messages.");
    } else {
      StringBuilder output = new StringBuilder("Stored Messages:\n\n");
      for (String msg : storedMessages)
        output.append(msg).append("\n\n"); 
      JOptionPane.showMessageDialog(null, output.toString());
    } 
  }
  
  private static void manageSentMessages() {
    String[] actions = { "a. Display senders & recipients", "b. Longest sent message", "c. Search by Message ID", "d. Search by recipient", "e. Delete by message hash", "f. Full sent report", "Back" };
    while (true) {
      int act = JOptionPane.showOptionDialog(null, "Select a message action:", "MANAGE SENT MESSAGES", -1, 3, null, (Object[])actions, actions[0]);
      if (act == 0) {
        if (sentMessages.isEmpty()) {
          JOptionPane.showMessageDialog(null, "No messages sent.");
          continue;
        } 
        StringBuilder sb = new StringBuilder("Senders & Recipients:\n");
        for (Message m : sentMessages)
          sb.append("Sender: User | Recipient: ").append(m.recipient).append("\n"); 
        JOptionPane.showMessageDialog(null, sb.toString());
        continue;
      } 
      if (act == 1) {
        if (sentMessages.isEmpty()) {
          JOptionPane.showMessageDialog(null, "No messages sent.");
          continue;
        } 
        Message longest = sentMessages.get(0);
        for (Message m : sentMessages) {
          if (m.text.length() > longest.text.length())
            longest = m; 
        } 
        JOptionPane.showMessageDialog(null, "Longest Message:\n" + String.valueOf(longest));
        continue;
      } 
      if (act == 2) {
        String idSearch = JOptionPane.showInputDialog("Enter Message ID to search:");
        if (idSearch == null)
          return; 
        boolean found = false;
        for (Message m : sentMessages) {
          if (m.id.equals(idSearch)) {
            JOptionPane.showMessageDialog(null, "Recipient: " + m.recipient + "\nMessage: " + m.text);
            found = true;
            break;
          } 
        } 
 if (!found)
          JOptionPane.showMessageDialog(null, "Message ID not found."); 
        continue;
      } 
      if (act == 3) {
        String recipientSearch = JOptionPane.showInputDialog("Enter recipient number:");
        if (recipientSearch == null)
          return; 
        StringBuilder matches = new StringBuilder();
        for (Message m : sentMessages) {
          if (m.recipient.equals(recipientSearch))
            matches.append(m).append("\n\n"); 
        } 
        JOptionPane.showMessageDialog(null, (matches.length() > 0) ? matches.toString() : "No messages found.");
        continue;
      } 
      if (act == 4) {
        String hashToDelete = JOptionPane.showInputDialog("Enter message hash to delete:");
        if (hashToDelete == null)
          return; 
        boolean removed = sentMessages.removeIf(m -> m.hash.equals(hashToDelete));
        JOptionPane.showMessageDialog(null, removed ? "Message deleted." : "Hash not found.");
        continue;
      } 
      if (act == 5) {
        if (sentMessages.isEmpty()) {
          JOptionPane.showMessageDialog(null, "No messages sent.");
          continue;
        } 
        StringBuilder report = new StringBuilder("Sent Messages Report:\n\n");
        for (Message m : sentMessages)
          report.append(m).append("\n\n"); 
        JOptionPane.showMessageDialog(null, report.toString());
        continue;
      } 
      break;
    }
  }
 private static String generateMessageID() {
    Random rand = new Random();
    StringBuilder id = new StringBuilder();
    for (int i = 0; i < 10; i++)
      id.append(rand.nextInt(10)); 
    return id.toString();
  }
  
  private static String generateMessageHash(String messageID, int index, String message) {
    String[] words = message.trim().split("\\s+");
    String firstWord = (words.length > 0) ? words[0].toUpperCase() : "";
    String lastWord = (words.length > 1) ? words[words.length - 1].toUpperCase() : firstWord;
    String hashPrefix = "(" + messageID.substring(0, 2) + ":" + index + ")";
    return hashPrefix + " " + firstWord + " " + lastWord;
  }
}

    
      
  

   class Message {
  String id;
  
  String recipient;
  
  String text;
  
  String hash;
  
  Message(String id, String recipient, String text, String hash) {
    this.id = id;
    this.recipient = recipient;
    this.text = text;
    this.hash = hash;
  }
  
  public String toString() {
    return "Message ID: " + this.id + "\nRecipient: " + this.recipient + "\nMessage: " + this.text + "\nHash: " + this.hash;
  }
}

