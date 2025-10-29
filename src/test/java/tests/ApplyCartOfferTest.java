package tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;

import static constants.Constants.*;
import static io.restassured.RestAssured.given;
import static library.CartOffer.calculateCartOfferBasedOnSegment;
import static org.hamcrest.Matchers.equalTo;
import io.restassured.parsing.Parser;
import org.junit.jupiter.api.Test;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.junit.jupiter.api.*;
import utils.ExtentReportManager;


public class ApplyCartOfferTest {

    private static ExtentReports extent;
    private ExtentTest test;

    @BeforeAll
    public static void setupReport() {
        extent = ExtentReportManager.getInstance();
    }

    @BeforeEach
    public void setup() {
        RestAssured.defaultParser = Parser.JSON;// Replace with your local service base URL
    }

    @Test
    public void testApplyFlatAmountOfferForP1Segment() {

        test = extent.createTest("Apply FLAT ₹10 offer for p1 segment using user id");
        try {
            String user_id = "1";
            String amount = "200";
            String segment = given()
                    .contentType(ContentType.JSON)
                    .when()
                    .get(REST_API_IP + USER_SEGMENT + "?user_id=" + user_id)
                    .then()
                    .statusCode(200)
                    .using().defaultParser(Parser.JSON)
                    .extract()
                    .path("segment");

            test.log(Status.INFO, "Fetched the User segment using user id. User Segment as " + segment);
            int expectedAmount = calculateCartOfferBasedOnSegment(segment, amount);
            given()
                    .contentType(ContentType.JSON)
                    .body("{\"cart_value\": \"200\",\"user_id\": \"" + user_id + "\", \"restaurant_id\":\"1\"}")
                    .when()
                    .post(REST_API_IP + APPLY_CART_OFFER)
                    .then()
                    .statusCode(200)
                    .using().defaultParser(Parser.JSON)
                    .body("cart_value", equalTo("" + expectedAmount));
            test.log(Status.PASS, "Cart offer applied successfully, final cart_value = 190");// Expect ₹10 flat off
        }catch (Exception e) {
            test.log(Status.FAIL, e.getMessage());
            Assertions.fail(e);
        }
        }

    @Test
    public void testApplyFlatAmountOfferForP2Segment() {

        test = extent.createTest("Apply FLAT 10% offer for p2 segment using user id");
        try {
            String user_id = "2";
            String amount = "200";
            String segment = given()
                    .contentType(ContentType.JSON)
                    .when()
                    .get(REST_API_IP + USER_SEGMENT + "?user_id=" + user_id)
                    .then()
                    .statusCode(200)
                    .using().defaultParser(Parser.JSON)
                    .extract()
                    .path("segment");

            test.log(Status.INFO, "Fetched the User segment using user id. User Segment as " + segment);
            int expectedAmount = calculateCartOfferBasedOnSegment(segment, amount);
            given()
                    .contentType(ContentType.JSON)
                    .body("{\"cart_value\": \"" + amount + "\",\"user_id\": \"" + user_id + "\", \"restaurant_id\":\"1\"}")
                    .when()
                    .post(REST_API_IP + APPLY_CART_OFFER)
                    .then()
                    .statusCode(200)
                    .using().defaultParser(Parser.JSON)
                    .body("cart_value", equalTo("" + expectedAmount));
            test.log(Status.PASS, "Cart offer applied successfully, final cart_value = " + expectedAmount);// Expect ₹10 flat off
        }catch (Exception e) {
            test.log(Status.FAIL, e.getMessage());
            Assertions.fail(e);
        }
        }

    @Test
    public void testApplyFlatAmountOfferForP3Segment() {

        test = extent.createTest("Apply No offer for p3 segment using user id");
        try {

            String user_id = "3";
            String amount = "200";
            String segment = given()
                    .contentType(ContentType.JSON)
                    .when()
                    .get(REST_API_IP + USER_SEGMENT + "?user_id=" + user_id)
                    .then()
                    .statusCode(200)
                    .using().defaultParser(Parser.JSON)
                    .extract()
                    .path("segment");

            test.log(Status.INFO, "Fetched the User segment using user id. User Segment as " + segment);
            int expectedAmount = calculateCartOfferBasedOnSegment(segment, amount);
            given()
                    .contentType(ContentType.JSON)
                    .body("{\"cart_value\": \"" + amount + "\",\"user_id\": \"" + user_id + "\", \"restaurant_id\":\"1\"}")
                    .when()
                    .post(REST_API_IP + APPLY_CART_OFFER)
                    .then()
                    .statusCode(200)
                    .using().defaultParser(Parser.JSON)
                    .body("cart_value", equalTo("" + expectedAmount));
            test.log(Status.PASS, "No offer applied successfully, final cart_value = " + expectedAmount);// Expect ₹10 flat off
        }catch (Exception e) {
            test.log(Status.FAIL, e.getMessage());
            Assertions.fail(e);
        }
        }

    @Test
    public void testInvalidUserID() {

        test = extent.createTest("Fetching UserID Using Invalid ID");
        try {
            String user_id = "4";
            given()
                    .contentType(ContentType.JSON)
                    .when()
                    .get(REST_API_IP + USER_SEGMENT + "?user_id=" + user_id)
                    .then()
                    .statusCode(400)
                    .using().defaultParser(Parser.JSON)
                    .body("Error_Message", equalTo("No User Found"));
            test.log(Status.PASS, "User Doesn't Exists In Database");// Expect ₹10 flat off
        }catch (Exception e) {
            test.log(Status.FAIL, e.getMessage());
            Assertions.fail(e);
        }
        }

    @Test
    public void testInvalidAmount() {

        test = extent.createTest("Provide Invalid Amount (<=0) ");
        try {
            String user_id = "3";
            String amount = "0";
            String segment = given()
                    .contentType(ContentType.JSON)
                    .when()
                    .get(REST_API_IP + USER_SEGMENT + "?user_id=" + user_id)
                    .then()
                    .statusCode(200)
                    .using().defaultParser(Parser.JSON)
                    .extract()
                    .path("segment");

            test.log(Status.INFO, "Fetched the User segment using user id. User Segment as " + segment);
            int expectedAmount = calculateCartOfferBasedOnSegment(segment, amount);
            given()
                    .contentType(ContentType.JSON)
                    .body("{\"cart_value\": \"" + amount + "\",\"user_id\": \"" + user_id + "\", \"restaurant_id\":\"1\"}")
                    .when()
                    .post(REST_API_IP + APPLY_CART_OFFER)
                    .then()
                    .statusCode(400)
                    .using().defaultParser(Parser.JSON)
                    .body("Error_Message", equalTo("Provide Valid Amount"));
            test.log(Status.PASS, "Invalid Amount Data");// Expect ₹10 flat off
        }catch (Exception e) {
            test.log(Status.FAIL, e.getMessage());
            Assertions.fail(e);
        }
    }

    @AfterAll
    public static void tearDown() {
        extent.flush(); // Generates the HTML report
        System.out.println("✅ Report generated: " + System.getProperty("user.dir") + "/reports/TestReport.html");
    }

}

