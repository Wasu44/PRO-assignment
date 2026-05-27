package Model;

import Network.NetworkClient;
import Shared.Message;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;

public class ClientVinylModel implements PropertyChangeSubject {
    private NetworkClient networkClient;
    private PropertyChangeSupport support;
    private List<Vinyl> vinyls;
    private String activeUser;

    public ClientVinylModel(NetworkClient networkClient) {
        this.networkClient = networkClient;
        this.support = new PropertyChangeSupport(this);
        this.vinyls = new ArrayList<>();
        
        networkClient.addPropertyChangeListener("ListUpdate", evt -> {
            List<Vinyl> newVinyls = (List<Vinyl>) evt.getNewValue();
            updateLocalVinyls(newVinyls);
        });
        
        networkClient.addPropertyChangeListener("Error", evt -> {
            System.err.println("Server Error: " + evt.getNewValue());
        });
    }
    
    public void setActiveUser(String user) {
        this.activeUser = user;
    }
    
    public String getActiveUser() {
        return activeUser;
    }

    private void updateLocalVinyls(List<Vinyl> newVinyls) {
        // Because Gson bypasses the constructor, the transient currentState is null,
        // but stateName is populated correctly. The Vinyl class falls back to stateName 
        // if currentState is null, so it works seamlessly!
        
        this.vinyls = newVinyls;
        support.firePropertyChange("LibraryChanged", null, new ArrayList<>(this.vinyls));
    }

    public void requestList() {
        Message msg = new Message();
        msg.setAction("GET_LIST");
        networkClient.sendMessage(msg);
    }

    public void reserve(Vinyl vinyl) {
        if (vinyl != null) networkClient.sendMessage(new Message("RESERVE", vinyl.getTitle(), activeUser));
    }

    public void borrow(Vinyl vinyl) {
        if (vinyl != null) networkClient.sendMessage(new Message("BORROW", vinyl.getTitle(), activeUser));
    }

    public void returnVinyl(Vinyl vinyl) {
        if (vinyl != null) networkClient.sendMessage(new Message("RETURN", vinyl.getTitle(), activeUser));
    }

    public void remove(Vinyl vinyl) {
        if (vinyl != null) {
            Message msg = new Message();
            msg.setAction("REMOVE");
            msg.setTitle(vinyl.getTitle());
            networkClient.sendMessage(msg);
        }
    }

    public void addVinyl(String title, String artist, int year) {
        Message msg = new Message();
        msg.setAction("ADD");
        msg.getVinyls().add(new Vinyl(title, artist, year));
        networkClient.sendMessage(msg);
    }

    @Override
    public void addPropertyChangeListener(String name, PropertyChangeListener listener) {
        support.addPropertyChangeListener(name, listener);
    }

    @Override
    public void removePropertyChangeListener(String name, PropertyChangeListener listener) {
        support.removePropertyChangeListener(name, listener);
    }
}
