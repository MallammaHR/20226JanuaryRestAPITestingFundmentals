package POSTAPITEST;

import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class POSTAPIWithXLML 
{
	@Test
	public void bodyWithXMLTest()
	{
		RestAssured.baseURI="http://postman-echo.com";
		
		String payloadXML="<dependency>\r\n"
				+ "			<groupId>io.rest-assured</groupId>\r\n"
				+ "			<artifactId>rest-assured</artifactId>\r\n"
				+ "			<version>5.5.6</version>\r\n"
				+ "			<scope>test</scope>\r\n"
				+ "		</dependency>";
		
		given().log().all()
			.contentType("application/xml;charset=utf-8")
				.body(payloadXML)
					.when()
						.post("/post")
							.then().log().all()
								.assertThat()	
									.statusCode(200);
	}

}
