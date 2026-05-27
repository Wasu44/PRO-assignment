package Server;

import Model.VinylLibraryModel;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class VinylServer {
    private VinylLibraryModel model;
    private int port;

    public VinylServer(VinylLibraryModel model, int port) {
        this.model = model;
        this.port = port;
    }

    public void start() {
        Log.getInstance().log("Starting VinylServer on port " + port, "Server");
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                Socket socket = serverSocket.accept();
                Log.getInstance().log("Client connected", socket.getInetAddress().getHostAddress());
                
                ClientHandler handler = new ClientHandler(socket, model);
                new Thread(handler).start();
            }
        } catch (IOException e) {
            Log.getInstance().log("Server error: " + e.getMessage(), "Server");
        }
    }
}
