package t;


import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class T2 {

    WebDriver driver;

    @Test
    public void t2(){
        driver = new ChromeDriver();
        Cookie cookie = new Cookie("tokenp_","YXNkZjE3NjgwMzg=");
        driver.get("https://www.demoblaze.com/index.html");
        driver.manage().addCookie(cookie);
        driver.get("https://www.demoblaze.com/index.html");


    }
}
