package DeserializationWithJSONArrayResponse;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.response.Response;

 
public class GETAllUserTest
{
	@Test
	public void getAllUserTests()
	{
		RestAssured.baseURI="https://gorest.co.in";
		
		
		Response response =given().log().all()
		.header("Authorization","Bearer b7ea308143b2c75a5404ea4936760510faf8721c6dd4f88469114b0f852e50b0")
		.when()
		.get("/public/v2/users");
		
		response.prettyPrint();
		
		
		
		//Deserialization:json to pojo
		
		ObjectMapper mapper = new ObjectMapper();
		
		 try {
				 //json array as response -->User.class
			 //here we are using the JSON array as response and the array response :so we are using the User[].class
				User[] userRes = mapper.readValue(response.getBody().asString(), User[].class);
				
				System.out.println("The De-Serialized User Response is : "+userRes);
				
				for(User user : userRes)
				{
				  System.out.println("id : "+user.getId());
				 System.out.println("name : "+user.getName());
				 System.out.println("email : "+user.getEmail());
				 System.out.println("geneder : "+user.getGender());
				 System.out.println("status  : "+user.getStatus());
				}
			
		} catch (JsonMappingException e) {
	
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			
			e.printStackTrace();
		}
		
	}
}
