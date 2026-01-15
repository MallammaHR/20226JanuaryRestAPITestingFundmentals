package PETAPI;

import static io.restassured.RestAssured.given;

import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import PETAPI.Pet.Tag;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreatePetUsingBuilder 
{
	 @Test
	 public void createPetUsingBuilderTest()
	 {
		 RestAssured.baseURI = "https://petstore.swagger.io";
	
		Pet.Category category=new Pet.Category.CategoryBuilder()
							.id(200)
							.name("Cat")
							.build();
		
		Pet.Tag tag1 = new  Pet.Tag.TagBuilder()
					  .id(200)
					  .name("Red")
					  .build();
		
		Pet.Tag tag2 =new Pet.Tag.TagBuilder()
				.id(300)
				.name("white")
				.build();
		
		List<Tag> tags =Arrays.asList(tag1,tag2);
		
		List<String> photoUrls =Arrays.asList("https://ex.com","https://dog.com");
		
		Pet pet =new Pet.PetBuilder()
				.id(1)
				.name("Bunny")
				.status("avaialbale")
				.category(category)
				.Tags(tags)
				.photoUrls(photoUrls)
				.build();
		 
		 
		 //POJO to JSON : serialization
		Response response = given().log().all()
		 	.contentType(ContentType.JSON)
		 	.body(pet)
		 	.when().log().all()
		 	.post("/v2/pet");
		 	
		response.prettyPrint();
		
		//Deserialization:JSOn to POJO,its single pet so we are going to use without array
		
		ObjectMapper mapper = new ObjectMapper();
		
		try {
			Pet petRes = mapper.readValue(response.getBody().asString(),Pet.class);
			
			System.out.println("The id is : "+petRes.getId());
			System.out.println("The name is : "+petRes.getName());
			System.out.println("The status is : "+petRes.getStatus());
			System.out.println("The photoUrls is : "+petRes.getPhotoUrls());
			System.out.println("The category-id is : "+petRes.getCategory().getId());
			System.out.println("The category-name is : "+petRes.getCategory().getName());
			
			
			System.out.println("The tag-id is : "+petRes.getTags().get(0).getId());
			System.out.println("The tag-name is : "+petRes.getTags().get(0).getName());
			
			System.out.println("The tag-id is : "+petRes.getTags().get(1).getId());
			System.out.println("The tag-nameis : "+petRes.getTags().get(1).getName());
			
		} catch (JsonMappingException e) {
		
			e.printStackTrace();
		} catch (JsonProcessingException e) {
		
			e.printStackTrace();
		}
		
	 }
}
