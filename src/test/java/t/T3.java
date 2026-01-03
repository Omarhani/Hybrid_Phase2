package t;

import com.google.gson.JsonObject;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class T3 {

    WebDriver driver;
    JsonObject loginObject = new JsonObject();
    String response;
    String accessToken;

    @Test
    public void t3() {
        loginObject.addProperty("username", "asdf");
        loginObject.addProperty("password", "YXNkZg==");

        Response res = given().contentType(ContentType.JSON)
                .body(loginObject.toString())
                .when().post("https://api.demoblaze.com/login");
        response = res.getBody().asString();

        accessToken = response.replace("\"Auth_token: ", "")
                .replace("\"", "");
        driver = new ChromeDriver();

        driver.get("https://www.demoblaze.com/index.html");
        System.out.println(accessToken);
        Cookie cookie = new Cookie("tokenp_",  "YXNkZjE3NjM4MDE=");
        driver.manage().addCookie(cookie);
        driver.get("https://www.demoblaze.com/index.html");

    }
}
