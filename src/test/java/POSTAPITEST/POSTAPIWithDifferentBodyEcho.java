package POSTAPITEST;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
public class POSTAPIWithDifferentBodyEcho 
{
	@Test
	public void bodyWithTextTest() {
		
		RestAssured.baseURI="http://postman-echo.com";
		
		
		String payload ="This is Mallamma Here......";
		
		given().log().all()	
			.contentType(ContentType.TEXT)
				.body(payload)
				.when()
					.post("/post")
						.then().log().all()
							.assertThat()
								.statusCode(200);
	}
}
