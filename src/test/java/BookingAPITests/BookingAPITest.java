package BookingAPITests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;

import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*; 


public class BookingAPITest
{
	
	String tokenID;

	int bookingID;
	@BeforeMethod
	public void getTOKEN() {
		RestAssured.baseURI="https://restful-booker.herokuapp.com";
		
		Credentials creds =new Credentials("admin","password123");
		tokenID=given().log().all()
		.contentType(ContentType.JSON)
		.body(creds)
		.when()
		.post("/auth")
		.then().log().all()
		.extract()
		.path("token");
		
		System.out.println("The Token ID is : "+tokenID);
	}
	
	@Test
	public void getBookingTest() {
		int  newBookingId=createBooking();
		given().log().all()
		.pathParam("bookingId", newBookingId)
		.when()
		.get("/booking/{bookingId}")
		.then().log().all()
		.statusCode(200)
		.body("firstname",equalTo("Jim"))
		.and()
		.body("bookingdates.checkin",equalTo("2018-01-01"));
		
	}
//	
	@Test
	public void createBookingTest() {
		int  newBookingId=createBooking();
		Assert.assertNotNull(newBookingId);
		
	}
	
	
	//3.Update call

	
//	
	
	//2nd way
	@Test
	public void GETBookingTest() {
	    RestAssured.baseURI = "https://restful-booker.herokuapp.com";

	    int bookingId =
	            given()
	                .log().all()
	            .when()
	            .get("/booking/{bookingId}")
	            .then()
	                .log().all()
	                .statusCode(200)
	                .extract()
	                .path("[0].bookingid"); // get first booking id from list

	    Assert.assertNotNull(bookingId, "Booking ID should not be null");

	}
	
	//1.POST-create Booking
	@Test
	public int createBooking() {
		 bookingID=given().log().all()
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "    \"firstname\" : \"Jim\",\r\n"
				+ "    \"lastname\" : \"Brown\",\r\n"
				+ "    \"totalprice\" : 111,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2018-01-01\",\r\n"
				+ "        \"checkout\" : \"2019-01-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
				+ "}")//here i am copy pasting the whole body because i learnt so far simple key and value pair POJO and not inner class and sub-attributes (paren to child)
		.when()
		.post("/booking")
		.then().log().all().assertThat().statusCode(200)
		.extract()
		.path("bookingid");
		
		System.out.println("The new booking id is : " +bookingID);
		return bookingID;
	}
}
