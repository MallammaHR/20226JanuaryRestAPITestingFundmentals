package JaywayJSONPathConcepts;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.jayway.jsonpath.ReadContext;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import com.jayway.jsonpath.*;


public class JsonPathFunctionTest 
{
	
	@Test
	public void getProductAPITest_JsonPath() {

		RestAssured.baseURI = "https://fakestoreapi.com";

		Response response = given().log().all().when().get("/products");

		String responseBody = response.getBody().asString();
		response.prettyPrint();
		System.out.println("The response body is : " + responseBody);

		ReadContext ctx = com.jayway.jsonpath.JsonPath.parse(responseBody);

		Double minPrice = ctx.read("min($[*].price)");
		System.out.println("min price: "+ minPrice);
		
		
		Double maxPrice = ctx.read("max($[*].price)");
		System.out.println("max price: "+ maxPrice);
		
		Double avgPrice = ctx.read("avg($[*].price)");
		System.out.println("avg price: "+ avgPrice);
		
		Integer length = ctx.read("length($)");
		System.out.println("Length: "+ length);
				
		Double sumPrice = ctx.read("sum($[*].price)");
		System.out.println("sum of prices: "+ sumPrice);
		
		
	
		
	}

}
