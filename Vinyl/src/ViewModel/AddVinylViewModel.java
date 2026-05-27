package ViewModel;

import Model.ClientVinylModel;

public class AddVinylViewModel {
    private ClientVinylModel model;

    public AddVinylViewModel(ClientVinylModel model) {
        this.model = model;
    }

    public void addVinyl(String title, String artist, String yearText) {
        if (title.isEmpty() || artist.isEmpty() || yearText.isEmpty()) return;
        try {
            int year = Integer.parseInt(yearText);
            model.addVinyl(title, artist, year);
        } catch (NumberFormatException e) {
            System.err.println("Invalid year format");
        }
    }
}
