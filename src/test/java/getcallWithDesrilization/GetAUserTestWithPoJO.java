package getcallWithDesrilization;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import createUserWithLombok.UserLombok;

import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;

import io.restassured.response.Response;

public class GetAUserTestWithPoJO
{

	@Test
	public void goRestAPI() {
		

		RestAssured.baseURI = "https://gorest.co.in";
		

		Response response  = given().log().all()
				.header("authorization", "Bearer b494ef9c3245a2bceb02676490ef443fd79df5d3241d0bd9ebe743eb04fff248")
				.when()
				.get("/public/v2/users/8303107");
	
		response.prettyPrint();
		//Deserialization
		String responseBody=response.asString();	
		System.out.println(responseBody);
		//com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException
		ObjectMapper mapper= new ObjectMapper();
		try {
		User userResponse=mapper.readValue(response.getBody().asString(),User.class);
		//Json to POJO(responsebody=JSON and user.class=POJO,userResponse=4 attributes
		//User.class=5 attributes
		System.out.println(userResponse);
		 
		Assert.assertEquals(userResponse.getName(), "Lidia");
		Assert.assertEquals(userResponse.getEmail(), "apiautomation1766162368722@opencart.com");
		Assert.assertEquals(userResponse.getGender(),"female");
		Assert.assertEquals(userResponse.getStatus(),"active");
		Assert.assertEquals(userResponse.getId(),8303107);
		} catch (JsonMappingException e) {
		
		e.printStackTrace();
		} catch (JsonProcessingException e) {

			e.printStackTrace();
		}
		
		
				
}
}
