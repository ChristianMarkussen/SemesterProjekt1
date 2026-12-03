package mediator;
import model.Oversigt;

public interface OversigtPersistence {
    void save(Oversigt oversigt) throws PersistenceException;

    Oversigt load() throws PersistenceException;
}
