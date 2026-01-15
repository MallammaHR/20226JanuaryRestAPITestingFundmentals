package POSTAPITEST;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.File;
public class POSTAPIWithMultiParttextFile
{
	@Test
	public void bodywithMultiPartTest() {
		
		RestAssured.baseURI ="http://postman-echo.com";
		
		given()
		.contentType(ContentType.MULTIPART)
			.multiPart("name","Mallamma")
				.multiPart("resume",new File("/Users/Mallukinnis/APIAPPLICATION.pdf"))
					.when()
						.post("/post")
							.then().log().all()
								.statusCode(200);
		
	}
}
	
//multipart=



//in postman -> if we attach a file ,the data will be base64 encoded ,nd server will decode it (method name multipart

//in rest assured ==>