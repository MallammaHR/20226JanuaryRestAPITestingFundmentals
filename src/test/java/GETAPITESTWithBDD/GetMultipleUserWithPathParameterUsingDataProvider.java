package GETAPITESTWithBDD;

import io.restassured.RestAssured;
import io.restassured.RestAssured.*;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeMethod;

public class GetMultipleUserWithPathParameterUsingDataProvider
{
	@BeforeMethod
	public void setUp()
	{
		RestAssured.baseURI ="https://gorest.co.in";
	}
	
	@Test
	public void GetSingleUserWithPathParameter() 
	{
			
	}
}
