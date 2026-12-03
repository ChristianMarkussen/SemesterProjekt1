package mediator;

public class PersistenceException extends Exception{
    public PersistenceException(String message){
        super(message);
    }

    public PersistenceException(String message, Exception cause){
        super(message, cause);
    }
}
