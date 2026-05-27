import Model.Simulator;
import Model.VinylLibraryModel;
import Server.VinylServer;

public class ServerMain {
    public static void main(String[] args) {
        VinylLibraryModel model = new VinylLibraryModel();
        
        // Start the background simulation thread
        Thread simulatorThread = new Thread(new Simulator(model));
        simulatorThread.setDaemon(true);
        simulatorThread.start();
        
        VinylServer server = new VinylServer(model, 1234);
        server.start();
    }
}
