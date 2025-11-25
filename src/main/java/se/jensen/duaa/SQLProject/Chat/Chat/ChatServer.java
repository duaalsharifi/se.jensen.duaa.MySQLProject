package Chat;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;


public class ChatServer {

    private final int port;
    private final Set<ClientHandler> clients = ConcurrentHashMap.newKeySet();

    public ChatServer(int port) {
        this.port = port;
    }

    public void start() throws IOException {
        System.out.println("Server startar på port " + port + "...");
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                ClientHandler clientHandler = new ClientHandler(clientSocket, this);
                clients.add(clientHandler);
                new Thread(clientHandler, "Client-" + clientSocket.getPort()).start();

            }
        } catch (IOException e) {
            System.err.println("Fel vid start av server: " + e.getMessage());
            e.printStackTrace();
        }
    }

    void broadcast(String message, ClientHandler sender) {
        System.out.println("Meddelande från " + sender.getUser().getUsername() + ": " + message);
        for (ClientHandler client : clients) {
            if (client != sender) {
                client.sendMessage(sender.getUser().getUsername() + ": " + message);
            }
        }
    }

    void removeClient(ClientHandler client) {
        clients.remove(client);
        System.out.println(client.getUser().getUsername() + "kopplade från.");
    }

}




