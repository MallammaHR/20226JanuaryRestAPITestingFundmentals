package POSTAPITEST;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

import java.io.*;

import static io.restassured.RestAssured.*;

public class POSTAPIWithSinglePDFBinary {
	
	@Test
	public void bodyWithPDFFileTest()
	{
		RestAssured.baseURI ="http://postman-echo.com";
		
		given().log().all()
			.contentType("application/pdf")
				.body(new File("/Users/Mallukinnis/APIAPPLICATION.pdf"))
				.when()
				 .post("/post")
				  .then().log().all()
				   .assertThat()
				   	.statusCode(200);	
	}

}
