package View;

import ViewModel.AddVinylViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class AddVinylView {
    @FXML private TextField titleField;
    @FXML private TextField artistField;
    @FXML private TextField yearField;

    private AddVinylViewModel viewModel;

    public AddVinylView(AddVinylViewModel viewModel) {
        this.viewModel = viewModel;
    }

    public void onAddPressed() {
        viewModel.addVinyl(titleField.getText(), artistField.getText(), yearField.getText());
        titleField.clear();
        artistField.clear();
        yearField.clear();
    }
}
