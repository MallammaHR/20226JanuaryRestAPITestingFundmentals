package GETAPIWithNonBDD;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.specification.*;
public class GETAPIContactTest 
{
	
	@Test
	public void getContactTest()
	{
		RestAssured.baseURI ="https://thinking-tester-contact-list.herokuapp.com";
		

		RequestSpecification request=RestAssured.given();
		
		request.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTNiMzk4ZTAzZmNjNDAwMTUyZTI3MjYiLCJpYXQiOjE3NjU2NTM3ODF9.Bq50RmMFjNBFlL7dyXqKWDyHTuVaiBEfDy1dWkOx8d8");
		
		request.get("/contacts");
				
	}
}
