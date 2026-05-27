package View;

import Model.Vinyl;
import ViewModel.VinylListViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;

public class VinylListView {
  @FXML
  private ListView<Vinyl> vinylListView;

  private VinylListViewModel viewModel;

  public VinylListView(VinylListViewModel viewModel) {
    this.viewModel = viewModel;
  }

  public void initialize() {
    vinylListView.setItems(viewModel.getVinyls());
  }
  
  public void onSortTitlePressed() {
      viewModel.setSortStrategy(new ViewModel.SortByTitle());
  }

  public void onSortYearPressed() {
      viewModel.setSortStrategy(new ViewModel.SortByYear());
  }

  public void onReservePressed() {
    viewModel.reserve(vinylListView.getSelectionModel().getSelectedItem());
  }

  public void onBorrowPressed() {
    viewModel.borrow(vinylListView.getSelectionModel().getSelectedItem());
  }

  public void onReturnPressed() {
    viewModel.returnVinyl(vinylListView.getSelectionModel().getSelectedItem());
  }

  public void onRemovePressed() {
    viewModel.remove(vinylListView.getSelectionModel().getSelectedItem());
  }
}
