import model.MSAList;
import model.StandardList;
import model.StandardListType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StandardListTest {

    @Test
    public void getType()
    {
        MSAList msaList = new MSAList();
        StandardList standardList = new StandardList(StandardListType.Movie, msaList);

        StandardListType result = standardList.getType();
        assertEquals(StandardListType.Movie,standardList.getType());
    }


}