package mediator;

import model.Oversigt;

public interface OversigtPersistence
{
    Oversigt load() throws PersistenceException;
    void save(Oversigt oversigt) throws PersistenceException;
}
