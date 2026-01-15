package AuthAPITest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;


public class APIKeyTest {
	
	@Test
	public void getAlbumsTest() {
		RestAssured.baseURI = "https://generativelanguage.googleapis.com";
		
		RestAssured.given().log().all()
				.queryParam("key", "AIzaSyAZ3tYw0DZQObvy4afJRIJhAlnOSSzshYA")
				.contentType(ContentType.JSON)
				.body("{\n"
						+ "    \"contents\": [\n"
						+ "        {\n"
						+ "            \"parts\": [\n"
						+ "                {\n"
						+ "                    \"text\": \"Explain how xpath works in selenium\"\n"
						+ "                }\n"
						+ "            ]\n"
						+ "        }\n"
						+ "    ]\n"
						+ "}")
				
				.when().urlEncodingEnabled(false)
					.post("/v1beta/models/gemini-2.5-flash:generateContent")
					.then().log().all()
					.assertThat()
					.statusCode(200);
					
	}
					
}
