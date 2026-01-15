package getcallWithDesrilization;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;


public class GetUserTestWithLombok {
	@Test
	public void getUserTestWIthLombok() {
		RestAssured.baseURI = "https://gorest.co.in";

		Response response = given().log().all()
				.header("authorization", "Bearer b494ef9c3245a2bceb02676490ef443fd79df5d3241d0bd9ebe743eb04fff248")
				.when().get("/public/v2/users/8303107");

		response.prettyPrint();

		System.out.println("The body response is : " + response.then().log().all());

		// deserialszation
		ObjectMapper mapper = new ObjectMapper();

		try {
			Userlombok responseBody=mapper.readValue(response.getBody().asString(),Userlombok.class);
			
			Assert.assertEquals(responseBody.getName(), "Lidia");
			Assert.assertEquals(responseBody.getEmail(), "apiautomation1766162368722@opencart.com");
			 
		} catch (JsonMappingException e) 
		{
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
