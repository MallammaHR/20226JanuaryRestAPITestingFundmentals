package POSTAPITEST;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;

public class POSTAPIWithJavascript 
{
	@Test
	public void bodywithJAVAScriptTest()
	{
		RestAssured.baseURI="http://postman-echo.com";
		
		String payloadJavascript = "<script>\r\n"
				+ "document.getElementById(\"demo\").innerHTML = 10.50;\r\n"
				+ "</script>";
		
		given().log().all()
			.contentType("application/javascript")
				.body(payloadJavascript)
					.when()
						.post("/post")
							.then().log().all()	
								.assertThat()
									.statusCode(200);
				
				
	}
}
