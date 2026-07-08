package server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler extends Thread {

    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;
    private String username;

    public ClientHandler(Socket socket) {

        try {

            this.socket = socket;

            reader = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            writer = new PrintWriter(
                    socket.getOutputStream(),
                    true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {

        try {

            username = reader.readLine();

            broadcast(">>> " + username + " joined the chat");

            String message;

            while ((message = reader.readLine()) != null) {

                broadcast(message);
            }

        } catch (Exception e) {

            System.out.println(username + " disconnected");

        } finally {

            ChatServer.clients.remove(this);

            broadcast(">>> " + username + " left the chat");
        }
    }

    private void broadcast(String message) {

        for (ClientHandler client : ChatServer.clients) {

            client.writer.println(message);
        }
    }
}