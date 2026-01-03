package t;


import com.google.gson.JsonObject;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class T1 {

    WebDriver driver;
    JsonObject loginObject = new JsonObject();
    String accessToken;
    String script;

    @Test
    public void t1() {
        loginObject.addProperty("email", "test21@test.test");
        loginObject.addProperty("password", "Testtest123!");

        Response response = given().contentType(ContentType.JSON)
                .body(loginObject.toString())
                .when().post("https://todo-app-2har.onrender.com/api/user/login");

        accessToken = response.jsonPath().getString("token");
        driver = new ChromeDriver();
        driver.get("https://todo-app-b96a5.web.app/");
        script = String.format("window.localStorage.setItem('%s','\"%s\"')",
                "authToken",
                accessToken);
        ((JavascriptExecutor) driver).executeScript(script);

        driver.get("https://todo-app-b96a5.web.app/");



    }


}
