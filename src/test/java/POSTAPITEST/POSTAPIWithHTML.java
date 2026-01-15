package POSTAPITEST;

import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
public class POSTAPIWithHTML
{
	
	@Test
	public void bodyWithHTMLTextTest()
	{
			RestAssured.baseURI="http://postman-echo.com";
			
			String payloadHTML="<!DOCTYPE html>\r\n"
					+ "<html>\r\n"
					+ "<body>\r\n"
					+ "<h1>JavaScript Numbers</h1>\r\n"
					+ "<p id=\"demo\"></p>\r\n"
					+ "</body>\r\n"
					+ "</html>\r\n";
			
			given().log().all()
				.contentType(ContentType.HTML)
					.body(payloadHTML)
						.when()
							.post("/post")
								.then().log().all()
									.assertThat()
										.statusCode(200);
										
					
	}

}
