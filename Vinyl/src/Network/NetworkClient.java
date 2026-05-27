package Network;

import Shared.Message;
import com.google.gson.Gson;

import java.beans.PropertyChangeSupport;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class NetworkClient implements Runnable {
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private PropertyChangeSupport support;
    private Gson gson;

    public NetworkClient(String host, int port) {
        support = new PropertyChangeSupport(this);
        gson = new Gson();
        try {
            socket = new Socket(host, port);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            new Thread(this).start(); // Start listening in background
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void addPropertyChangeListener(String name, java.beans.PropertyChangeListener listener) {
        support.addPropertyChangeListener(name, listener);
    }

    public void sendMessage(Message msg) {
        out.println(gson.toJson(msg));
    }

    @Override
    public void run() {
        try {
            while (true) {
                String response = in.readLine();
                if (response == null) break;
                
                Message msg = gson.fromJson(response, Message.class);
                if ("UPDATE_LIST".equals(msg.getAction())) {
                    support.firePropertyChange("ListUpdate", null, msg.getVinyls());
                } else if ("ERROR".equals(msg.getAction())) {
                    support.firePropertyChange("Error", null, msg.getError());
                }
            }
        } catch (IOException e) {
            System.err.println("Disconnected from server: " + e.getMessage());
        }
    }
}
