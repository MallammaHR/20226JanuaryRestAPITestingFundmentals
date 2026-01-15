package POSTAPITEST;
import io.restassured.RestAssured;
import static  io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import  io.restassured.response.Response;
import org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeMethod;


public class createUserAPITestWithJSONString {
	
	
	public static String getRandomEmailId()
	{
		return "autoation"+System.currentTimeMillis()+"@opencart.com";
	}
	@BeforeMethod
	public void setUp()
	{
		RestAssured.baseURI="https://gorest.co.in";
	}
	
	
	
	@Test
	public void createUserWithJsonStringTest() {
		
		String emailId=getRandomEmailId();
		given().log().all()
			.header("authorization","Bearer 6815a8903ba6980f7236a9625c24085a7fb1e25366947fab62424efb2c336461")
				.contentType(ContentType.JSON)
					.body("{\r\n"
							+ "    \"name\": \"MalluMani12\",\r\n"
							+ "    \"email\": \""+emailId+"\",\r\n"
							+ "    \"gender\": \"female\",\r\n"
							+ "    \"status\": \"active\"\r\n"
							+ "}")
				.when()
					.post("/public/v2/users")
						.then().log().all()
							.assertThat()
								.statusCode(201);						
	
						
		
							
				
	}

}
