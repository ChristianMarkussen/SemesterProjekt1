package mediator;

import java.util.ArrayList;
import java.util.Comparator;

import model.*;

public class OversigtModelManager implements oversigtModel
{
    private Oversigt oversigt;
    private final String filePath = "data.json";
    private final OversigtPersistence persistence;

    public OversigtModelManager()
    {
        persistence = new JsonFileOversigtPersistence(filePath);
        oversigt = loadFromJson();
    }

    // ---------- Titler ----------

    @Override public void addMSA(MSA msa)
    {
        oversigt.addMSA(msa);
        saveToJson();
    }

    @Override public void removeMSA(MSA msa)
    {
        oversigt.removeMSA(msa);
        saveToJson();
    }

    @Override public ArrayList<MSA> getAllMSAs()
    {
        return oversigt.getMsaList().getMSAs();
    }

    @Override public int getNumberOfMSAs()
    {
        return getAllMSAs().size();
    }

    // ---------- Lister ----------

    @Override public ArrayList<NamedList> getAllList()
    {
        return oversigt.getList();
    }

    @Override public ArrayList<NamedList> getUserList()
    {
        ArrayList<NamedList> result = new ArrayList<>();
        for (NamedList list : oversigt.getList())
        {
            if (list instanceof UserList)
            {
                result.add(list);
            }
        }
        return result;
    }

    @Override public void addUserList(String name)
    {
        if (name == null || name.trim().isEmpty())
        {
            throw new IllegalArgumentException("Listenavn må ikke være tomt");
        }
        for (NamedList list : oversigt.getList())
        {
            // ANTAGELSE: NamedList har getName()
            if (list.getName().equalsIgnoreCase(name.trim()))
            {
                throw new IllegalArgumentException(
                    "Der findes allerede en liste med navnet \"" + name.trim() + "\"");
            }
        }
        // ANTAGELSE: UserList har en konstruktør med ét String-argument
        oversigt.getList().add(new UserList(name.trim()));
        saveToJson();
    }

    @Override public void removeUserList(UserList list)
    {
        // ANTAGELSE: getList() returnerer selve listen og ikke en kopi
        oversigt.getList().remove(list);
        saveToJson();
    }

    @Override public void addMSAToUserList(MSA msa, UserList list)
    {
        // ANTAGELSE: UserList/NamedList har addMSA(MSA)
        list.addMSA(msa);
        saveToJson();
    }

    @Override public void removeMSAFromUserList(MSA msa, UserList list)
    {
        // ANTAGELSE: UserList/NamedList har removeMSA(MSA)
        list.removeMSA(msa);
        saveToJson();
    }

    // ---------- Søgning og filtrering ----------

    @Override public ArrayList<MSA> getMSAsByTitle(String title)
    {
        ArrayList<MSA> result = new ArrayList<>();
        for (MSA msa : getAllMSAs())
        {
            // ANTAGELSE: MSA har getTitle()
            if (msa.getTitle().toLowerCase().contains(title.toLowerCase()))
            {
                result.add(msa);
            }
        }
        return result;
    }

    @Override public ArrayList<MSA> getMSAsByGenre(Genre genre)
    {
        ArrayList<MSA> result = new ArrayList<>();
        for (MSA msa : getAllMSAs())
        {
            // ANTAGELSE: MSA har getGenres(), der returnerer en liste af Genre
            if (msa.getGenres().contains(genre))
            {
                result.add(msa);
            }
        }
        return result;
    }

    @Override public ArrayList<MSA> getMSAsByWatchStatus(WatchStatus status)
    {
        ArrayList<MSA> result = new ArrayList<>();
        for (MSA msa : getAllMSAs())
        {
            // ANTAGELSE: MSA har getWatchStatus()
            if (msa.getWatchStatus() == status)
            {
                result.add(msa);
            }
        }
        return result;
    }

    @Override public ArrayList<MSA> getFavorites()
    {
        ArrayList<MSA> result = new ArrayList<>();
        for (MSA msa : getAllMSAs())
        {
            // ANTAGELSE: MSA har isFavorite()
            if (msa.isFavorite())
            {
                result.add(msa);
            }
        }
        return result;
    }

    @Override public ArrayList<MSA> getMovies()
    {
        ArrayList<MSA> result = new ArrayList<>();
        for (MSA msa : getAllMSAs())
        {
            if (msa instanceof Movie)
            {
                result.add(msa);
            }
        }
        return result;
    }

    @Override public ArrayList<MSA> getSeries()
    {
        ArrayList<MSA> result = new ArrayList<>();
        for (MSA msa : getAllMSAs())
        {
            // Hvis Anime arver fra Series, skal anime ikke med her
            if (msa instanceof Series && !(msa instanceof Anime))
            {
                result.add(msa);
            }
        }
        return result;
    }

    @Override public ArrayList<MSA> getAnime()
    {
        ArrayList<MSA> result = new ArrayList<>();
        for (MSA msa : getAllMSAs())
        {
            if (msa instanceof Anime)
            {
                result.add(msa);
            }
        }
        return result;
    }

    // ---------- Sortering (returnerer en sorteret kopi) ----------

    private ArrayList<MSA> sorted(Comparator<MSA> comparator)
    {
        ArrayList<MSA> copy = new ArrayList<>(getAllMSAs());
        copy.sort(comparator);
        return copy;
    }

    // ANTAGELSE: MSA har getReleaseYear(), getDateAdded() og getRating()
    @Override public ArrayList<MSA> sortByNewestReleaseYear()
    {
        return sorted(Comparator.comparingInt(MSA::getReleaseYear).reversed());
    }

    @Override public ArrayList<MSA> sortByOldestReleaseYear()
    {
        return sorted(Comparator.comparingInt(MSA::getReleaseYear));
    }

    @Override public ArrayList<MSA> sortByNewestAdded()
    {
        return sorted(Comparator.comparing(MSA::getDateAdded).reversed());
    }

    @Override public ArrayList<MSA> sortByOldestAdded()
    {
        return sorted(Comparator.comparing(MSA::getDateAdded));
    }

    @Override public ArrayList<MSA> sortByHighestRating()
    {
        return sorted(Comparator.comparingInt(MSA::getRating).reversed());
    }

    @Override public ArrayList<MSA> sortByLowestRating()
    {
        return sorted(Comparator.comparingInt(MSA::getRating));
    }

    // ---------- Persistence ----------

    public void saveToJson()
    {
        try
        {
            persistence.save(oversigt);
        }
        catch (PersistenceException e)
        {
            e.printStackTrace();
        }
    }

    public Oversigt loadFromJson()
    {
        try
        {
            Oversigt loaded = persistence.load();
            return loaded != null ? loaded : new Oversigt();
        }
        catch (PersistenceException e)
        {
            // Første gang findes filen ikke: start med en tom oversigt
            // ANTAGELSE: Oversigt har en konstruktør uden argumenter
            return new Oversigt();
        }
    }
}