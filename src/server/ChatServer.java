package server;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.Vector;

public class ChatServer {

    public static Vector<ClientHandler> clients = new Vector<>();

    public static void main(String[] args) {

        try {

            ServerSocket serverSocket = new ServerSocket(5000);

            System.out.println("Server Started on Port 5000");

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println("New Client Connected");

                ClientHandler client = new ClientHandler(socket);

                clients.add(client);

                client.start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}