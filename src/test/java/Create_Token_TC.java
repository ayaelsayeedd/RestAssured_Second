import Builders.ReqBuilder;
import EndPoints.EndPoints;
import Pojo.Request.Create_Token_Request;
import Pojo.Response.Create_Token_Response;
import groovyjarjarantlr4.runtime.Token;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class Create_Token_TC extends Base {
    @Test
    public void Check_tokens_with_valid_credentials()
    {
        Create_Token_Request request=new Create_Token_Request();
        request.setUsername("admin");
        request.setPassword("password123");

        Create_Token_Response token=
        given().header("Content-Type","application/json")
                .body(request)
                .when().post(EndPoints.Auth)
                .then().log().all().statusCode(200).extract().as(Create_Token_Response.class);
        //System.out.println(token);
        Assert.assertEquals(token.getToken().isEmpty(),false);
    }

    @Test
    public void Check_Another_HTTPMethod_Negative()
    {

    }
    @Test
    public void Check_login_with_invalid_credentials()
    {
        Create_Token_Request request=new Create_Token_Request();
        request.setUsername("admin123");
        request.setPassword("password123");

        Response MyResponse=
                given().spec(ReqBuilder.SetRequest())
                        .body(request)
                        .when().post(EndPoints.Auth)
                        .then().log().all().statusCode(200).extract().response();

        System.out.println(MyResponse);
        JsonPath Js=MyResponse.jsonPath();
        Assert.assertEquals(Js.getString("reason"),"Bad credentials");
    }

}
