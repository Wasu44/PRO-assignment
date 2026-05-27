package ViewModel;

import Model.ClientVinylModel;
import Model.Vinyl;
import Model.VinylLibraryModel;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.beans.PropertyChangeEvent;
import java.util.ArrayList;
import java.util.List;

public class VinylListViewModel {
  private ClientVinylModel model;
  private ObservableList<Vinyl> vinyls;

  private SortStrategy sortStrategy;

  public VinylListViewModel(ClientVinylModel model) {
    this.model = model;
    this.vinyls = FXCollections.observableArrayList();
    this.sortStrategy = new SortByTitle(); // Default strategy
    this.model.addPropertyChangeListener("LibraryChanged", this::updateList);
  }
  
  public void setSortStrategy(SortStrategy strategy) {
      this.sortStrategy = strategy;
      // Re-sort the current list immediately when strategy changes
      List<Vinyl> currentList = new ArrayList<>(vinyls);
      sortStrategy.sort(currentList);
      vinyls.setAll(currentList);
  }

  private void updateList(PropertyChangeEvent evt) {
    Platform.runLater(() -> {
      List<Vinyl> newVinyls = new ArrayList<>((List<Vinyl>) evt.getNewValue());
      sortStrategy.sort(newVinyls);
      vinyls.clear();
      vinyls.addAll(newVinyls);
    });
  }

  public ObservableList<Vinyl> getVinyls() {
    // Ensure we trigger a fetch if the list is empty (first load)
    if (vinyls.isEmpty()) {
        model.requestList();
    }
    return vinyls;
  }

  public void reserve(Vinyl vinyl) {
    if (vinyl != null) model.reserve(vinyl);
  }

  public void borrow(Vinyl vinyl) {
    if (vinyl != null) model.borrow(vinyl);
  }

  public void returnVinyl(Vinyl vinyl) {
    if (vinyl != null) model.returnVinyl(vinyl);
  }

  public void remove(Vinyl vinyl) {
    if (vinyl != null) model.remove(vinyl);
  }
}
