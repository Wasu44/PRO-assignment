import Model.ClientVinylModel;
import Network.NetworkClient;
import View.AddVinylView;
import View.VinylListView;
import ViewModel.AddVinylViewModel;
import ViewModel.VinylListViewModel;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;
import java.util.Optional;

public class ClientMain extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        TextInputDialog dialog = new TextInputDialog("Szczepan");
        dialog.setTitle("Login");
        dialog.setHeaderText("Welcome to Vinyl Library");
        dialog.setContentText("Please enter your name:");
        
        Optional<String> result = dialog.showAndWait();
        String username = result.orElse("Anonymous");

        NetworkClient networkClient = new NetworkClient("localhost", 1234);
        ClientVinylModel model = new ClientVinylModel(networkClient);
        model.setActiveUser(username);
        
        // --- View 1: List View ---
        VinylListViewModel listVM = new VinylListViewModel(model);
        FXMLLoader listLoader = new FXMLLoader(getClass().getResource("View/VinylListView.fxml"));
        listLoader.setControllerFactory(controllerClass -> new VinylListView(listVM));
        primaryStage.setTitle("Vinyl Library - " + username);
        primaryStage.setScene(new Scene(listLoader.load()));
        primaryStage.show();
        
        // --- View 2: Add View ---
        AddVinylViewModel addVM = new AddVinylViewModel(model);
        FXMLLoader addLoader = new FXMLLoader(getClass().getResource("View/AddVinylView.fxml"));
        addLoader.setControllerFactory(controllerClass -> new AddVinylView(addVM));
        Stage addStage = new Stage();
        addStage.setTitle("Add New Vinyl");
        addStage.setScene(new Scene(addLoader.load()));
        // Position it nicely relative to the main stage
        addStage.setX(primaryStage.getX() + primaryStage.getWidth());
        addStage.setY(primaryStage.getY());
        addStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
