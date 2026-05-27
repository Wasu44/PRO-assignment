package ViewModel;

import Model.Vinyl;
import java.util.List;

public interface SortStrategy {
    void sort(List<Vinyl> vinyls);
}
