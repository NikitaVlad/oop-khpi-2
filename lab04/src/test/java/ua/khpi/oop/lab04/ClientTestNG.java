package ua.khpi.oop.lab04;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class ClientTestNG {
    @DataProvider(name = "invalidArgumentsClient")
    public Object[][] invalidArgumentsClient(){
        return new Object[][]{
                {null, "name"},
                {"", "namee"},
                {"1", null},
                {"1", ""}
        };
    }

    @Test (dataProvider = "invalidArgumentsClient")
    void constructorTest(String id, String name){
        assertThrows(IllegalArgumentException.class, () -> {
            new Client(id, name);
        });
    }
}
