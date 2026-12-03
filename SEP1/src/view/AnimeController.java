package view;

import model.*;

public class AnimeController extends SerieController {

    @Override
    protected Serie createNewSerie(String title, int rating, String description, String comment,
                                   int releaseYear, boolean favorite, WatchStatus watchStatus,
                                   boolean isPinned, ProductionStudio productionStudio) {
        return new Anime(title, rating, description, comment, releaseYear, favorite, watchStatus, isPinned, productionStudio);   // use your real Anime constructor, see below
    }


}
