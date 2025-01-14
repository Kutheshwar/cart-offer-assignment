package org.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        System.out.println("Hello");



        String jsonBody = "{\"title\":\"foo\",\"body\":\"bar\",\"userId\":1}";
        Response responsePost = RestAssured.given().headers("Content-type","application/json").body(jsonBody).when().post("/posts");
        System.out.println("Response Post "+responsePost.getStatusCode());

        Response response = RestAssured.given().when().get("/posts/9");
        System.out.println("Response :"+response.asString());
        String output = response.getBody().jsonPath().get("title");
        System.out.println("output title is === "+output);


    }
}