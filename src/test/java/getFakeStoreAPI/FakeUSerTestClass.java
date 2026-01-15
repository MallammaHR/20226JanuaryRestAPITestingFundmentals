package getFakeStoreAPI;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import getFakeStoreAPI.FakeUser.Address;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class FakeUSerTestClass 
{
	
	@Test
	public void createFakeUserTest()
	{
		RestAssured.baseURI = "https://fakestoreapi.com";
		
		Address.Geolocation geolocation = new Address.Geolocation("-37.3159", "81.1496");
		
		Address address = new Address("Banaglore","New Road" ,980,"12926-3874", geolocation);
		
		FakeUser.Name name = new FakeUser.Name("saanvi", "Rai");
		
		FakeUser fakeuser = new FakeUser("saanvi123#mail.com","SaanviTest","saanvi123","1-570-236-7033", name, address);
		
		//POJO to JSON
		Response response =given().log().all()
			.contentType(ContentType.JSON)
			.body(fakeuser)
		.when()
		.post("/users");
		
		response .prettyPrint();
		
		System.out.println("The Resoonse is : "+response );
		
		
		//Deserialsization:JSON to POJO
		
		ObjectMapper mapper = new ObjectMapper();
		
		try {
			FakeUser fakeRes = mapper.readValue(response.getBody().asString(), FakeUser.class);
			
			System.out.println(" email  : "+fakeRes.getEmail());
			System.out.println("name : "+fakeRes.getEmail());
			
		} catch (JsonMappingException e) {
		
			e.printStackTrace();
		} catch (JsonProcessingException e) {
	
			e.printStackTrace();
		}
		
	}	
}
