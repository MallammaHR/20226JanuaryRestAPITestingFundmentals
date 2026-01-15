package POSTAPITEST;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import java.io.*;

public class POSTAPIWithXLSX {
	

	@Test
	public void bodyWithXMLTest()
	{
		RestAssured.baseURI="http://postman-echo.com";
		
		
		given().log().all()
				.multiPart("file",new File("/Users/Mallukinnis/OneDrive/data.xlsx"))
					.when()
						.post("/post")
							.then().log().all()
								.assertThat()	
									.statusCode(200);
	}

}
