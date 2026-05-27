package ViewModel;

import Model.Vinyl;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortByTitle implements SortStrategy {
    @Override
    public void sort(List<Vinyl> vinyls) {
        Collections.sort(vinyls, new Comparator<Vinyl>() {
            @Override
            public int compare(Vinyl v1, Vinyl v2) {
                return v1.getTitle().compareToIgnoreCase(v2.getTitle());
            }
        });
    }
}
