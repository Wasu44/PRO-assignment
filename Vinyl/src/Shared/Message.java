package Shared;

import Model.Vinyl;
import java.util.ArrayList;
import java.util.List;

public class Message {
    private String action; // CONNECT, RESERVE, BORROW, RETURN, REMOVE, LIST_UPDATE, ERROR
    private String title;
    private String user;
    private String error;
    private List<Vinyl> vinyls;

    public Message() {
        this.vinyls = new ArrayList<>();
    }

    public Message(String action, String title, String user) {
        this.action = action;
        this.title = title;
        this.user = user;
        this.vinyls = new ArrayList<>();
    }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getUser() { return user; }
    public void setUser(String user) { this.user = user; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public List<Vinyl> getVinyls() { return vinyls; }
    public void setVinyls(List<Vinyl> vinyls) { this.vinyls = vinyls; }
}
