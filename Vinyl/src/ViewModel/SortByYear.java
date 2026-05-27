package ViewModel;

import Model.Vinyl;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortByYear implements SortStrategy {
    @Override
    public void sort(List<Vinyl> vinyls) {
        Collections.sort(vinyls, new Comparator<Vinyl>() {
            @Override
            public int compare(Vinyl v1, Vinyl v2) {
                return Integer.compare(v1.getYear(), v2.getYear());
            }
        });
    }
}
