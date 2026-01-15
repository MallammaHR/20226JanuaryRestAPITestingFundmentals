package BookingAPITests;

import org.testng.annotations.BeforeMethod;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;


public class GETCalllAPIBooking 
{
	//https://restful-booker.herokuapp.com/booking
	
	@BeforeMethod
	public void getBookingToken() {
		
		RestAssured.baseURI="https://restful-booker.herokuapp.com/booking";
		
		given().log().all();
	}
}
