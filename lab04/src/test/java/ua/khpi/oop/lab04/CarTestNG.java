package ua.khpi.oop.lab04;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class CarTestNG {
    @DataProvider(name = "invalidArgumentsCar")
    public Object[][] invalidArgumentsCar(){
        return new Object[][]{
                {null, "name", 250, true},
                {"", "name", 250, true},
                {"1", null, 250, true},
                {"1", "", 250, true},
                {"1", "name", 0, true},
                {"1", "name", -250, true}
        };
    }

    @Test (dataProvider = "invalidArgumentsCar")
    void constructorTest(String id, String model, double cost, boolean avl){
        assertThrows(IllegalArgumentException.class, () -> {
            new Car(id, model, cost, avl);
        });
    }

    @Test (dataProvider = "invalidArgumentsCar")
    void shortConstructorTest(String id, String model, double cost, boolean avl){
        assertThrows(IllegalArgumentException.class, () -> {
            new Car(id, model, cost);
        });
    }
}
