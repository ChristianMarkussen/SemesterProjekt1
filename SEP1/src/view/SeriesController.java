package view;
import model.*;

import static model.StandardListType.Series;

public class SeriesController extends SerieController{

    @Override
    protected Serie createNewSerie(String title, int rating, String description, String comment,
                                   int releaseYear, boolean favorite, WatchStatus watchStatus,
                                   boolean isPinned, ProductionStudio productionStudio) {
        return new Series(title, rating, description, comment, releaseYear, favorite, watchStatus, isPinned, productionStudio);
    }
}
