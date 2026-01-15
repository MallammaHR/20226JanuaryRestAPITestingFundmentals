//package DeserializationWithJSONArrayResponse;
//
//import static io.restassured.RestAssured.given;
//
//import org.testng.annotations.Test;
//
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.JsonMappingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//import io.restassured.RestAssured;
//import io.restassured.response.Response;
//
//public class GetAllProductTestJSONWithoutArryay 
//{
//	  
//	
//		@Test
//		public void getALlProductTest()
//		{
//			RestAssured.baseURI= "https://fakestoreapi.com";
//			
//			Response response =given().log().all()
//				.when()
//				.get("/products");
//			
//			response.prettyPrint();
//			
//			//JSON to POJO
//			ObjectMapper mapper = new ObjectMapper();
//			
//			try {
//				Products  p = mapper.readValue(response.getBody().asString(), Products.class);
//			
//					System.out.println("id : "+p.getId());
//					System.out.println("title : "+p.getTitle());
//					System.out.println("price :" +p.getPrice());
//					System.out.println("category : "+p.getCategory());
//					System.out.println("description : "+p.getDescription());
//					System.out.println("rating  : "+p.getRating());
//					
//					
//					System.out.println("rate : "+p.getRating().getRate());
//					System.out.println("count  : "+p.getRating().getCount());
//					
//				}
//			} catch (JsonMappingException e) {
//				
//				e.printStackTrace();
//			} catch (JsonProcessingException e) {
//				
//				e.printStackTrace();
//			}
//				
//			
//		}
//}
