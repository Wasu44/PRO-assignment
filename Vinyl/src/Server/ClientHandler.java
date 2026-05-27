package Server;

import Model.Vinyl;
import Model.VinylLibraryModel;
import Shared.Message;
import com.google.gson.Gson;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;

public class ClientHandler implements Runnable, PropertyChangeListener {
    private Socket socket;
    private VinylLibraryModel model;
    private BufferedReader in;
    private PrintWriter out;
    private boolean running;
    private String ipAddress;
    private Gson gson;

    public ClientHandler(Socket socket, VinylLibraryModel model) {
        this.socket = socket;
        this.model = model;
        this.running = true;
        this.ipAddress = socket.getInetAddress().getHostAddress();
        this.gson = new Gson();
        
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            
            model.addPropertyChangeListener("LibraryChanged", this);
        } catch (IOException e) {
            Log.getInstance().log("Error setting up ClientHandler: " + e.getMessage(), ipAddress);
        }
    }

    @Override
    public void run() {
        try {
            while (running) {
                String jsonLine = in.readLine();
                if (jsonLine == null) {
                    break;
                }
                
                Log.getInstance().log("Received: " + jsonLine, ipAddress);
                Message msg = gson.fromJson(jsonLine, Message.class);
                
                handleMessage(msg);
            }
        } catch (IOException e) {
            Log.getInstance().log("Connection lost", ipAddress);
        } finally {
            close();
        }
    }

    private void handleMessage(Message msg) {
        String action = msg.getAction();
        if (action == null) return;
        
        Vinyl targetVinyl = null;
        if (msg.getTitle() != null) {
            targetVinyl = model.getVinylByTitle(msg.getTitle());
        }

        try {
            switch (action) {
                case "GET_LIST":
                    sendCurrentList();
                    break;
                case "RESERVE":
                    if (targetVinyl != null) model.reserve(targetVinyl, msg.getUser());
                    break;
                case "BORROW":
                    if (targetVinyl != null) model.borrow(targetVinyl, msg.getUser());
                    break;
                case "RETURN":
                    if (targetVinyl != null) model.returnVinyl(targetVinyl, msg.getUser());
                    break;
                case "ADD":
                    if (msg.getVinyls() != null && !msg.getVinyls().isEmpty()) {
                        model.addVinyl(msg.getVinyls().get(0));
                    }
                    break;
                case "REMOVE":
                    if (targetVinyl != null) model.remove(targetVinyl);
                    break;
            }
        } catch (Exception e) {
            Message errorMsg = new Message();
            errorMsg.setAction("ERROR");
            errorMsg.setError(e.getMessage());
            out.println(gson.toJson(errorMsg));
            Log.getInstance().log("Sent Error: " + e.getMessage(), ipAddress);
        }
    }

    private void sendCurrentList() {
        List<Vinyl> vinyls = model.getVinyls();
        Message updateMsg = new Message();
        updateMsg.setAction("UPDATE_LIST");
        updateMsg.setVinyls(vinyls); // Send directly, Gson will ignore the transient VinylState
        
        out.println(gson.toJson(updateMsg));
        Log.getInstance().log("Broadcasted list update", ipAddress);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if (running) {
            sendCurrentList();
        }
    }

    private void close() {
        running = false;
        model.removePropertyChangeListener("LibraryChanged", this);
        try {
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
