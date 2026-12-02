import model.NamedList;
import model.UserList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NamedListTest {


    @Test
    public void getName()
    {
        NamedList namedList = new UserList("Fake");

        assertEquals("Fake",namedList.getName());
    }




}