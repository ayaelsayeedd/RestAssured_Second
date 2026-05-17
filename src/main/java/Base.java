import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;

public class Base {
    @BeforeMethod
    public void SetUp()
    {
        RestAssured.baseURI="https://restful-booker.herokuapp.com/";

    }
}
