import model.MSA;
import model.Movie;
import model.UserList;
import model.WatchStatus;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class UserListTest
{
    @Test
    public void addMSA()
    {
        UserList userList = new UserList("Fake");
        Movie movie = new Movie(12,"Real",4,"Bad","Really bad",1998,false,
            WatchStatus.noStatus,false,null);

        userList.addMSA(movie);

        assertEquals(1,userList.getSize());
        assertSame(movie,userList.getMSAs().get(0));
    }

    @Test
    public void removeMSA()
    {
        UserList userList = new UserList("Fake");
        Movie movie = new Movie(12,"Real",4,"Bad","Really bad",1998,false,WatchStatus.noStatus,false,null);
        userList.addMSA(movie);

        userList.removeMSA(movie);

        assertEquals(0,userList.getSize());

    }

    @Test
    public void getSize()
    {

        UserList userList = new UserList("Fake");
        Movie movie = new Movie(12,"Real",4,"Bad","Really bad",1998,false,WatchStatus.noStatus,false,null);
        userList.addMSA(movie);

        assertEquals(1,userList.getSize());

    }

    @Test
    public void getMSAs()
    {
        UserList userList = new UserList("Fake");
        Movie movie1 = new Movie(12,"Real",4,"Bad","Really bad",1998,false,WatchStatus.noStatus,false,null);
        Movie movie2 = new Movie(13,"Real",5,"Bad","Really bad",2000,false,WatchStatus.noStatus,false,null);
        userList.addMSA(movie1);
        userList.addMSA(movie2);

        ArrayList<MSA> result = userList.getMSAs();
        assertEquals(2,result.size());
        assertSame(movie1, result.get(0));
        assertSame(movie2, result.get(1));
    }
}