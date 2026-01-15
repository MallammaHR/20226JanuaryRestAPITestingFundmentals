package GETAPITESTWithBDD;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.BeforeMethod;
import java.util.*;

public class ProductAPITestFakerAPI
{
	@BeforeMethod
	public void setUp() {
		
		RestAssured.baseURI="https://fakestoreapi.com";
	}
	
	@Test
	public void getAllUsers() {
		
		Response response=given().log().all()
			.when()
				.get("/products");
		
		System.out.println("Status-Code is : "+response.statusCode());
		System.out.println("Status-Line : "+response.statusLine());
		
		response.prettyPrint();
		
		
		JsonPath js=response.jsonPath();
		
		////get the list of all the product
		///]\
		List<Integer> idList =js.getList("id");
		System.out.println("All the products id's : "+idList);
		
		//get all the price
		List<Double> priceList=js.getList("price");
		System.out.println("All the products price is : "+priceList);
		
		//get  all the rating of all the products 
		List<Double> rateList=js.getList("rating.rate");
		System.out.println("The rate of all the prodcuts : " +rateList);
		
		//get  all the count of all the products 
		List<Integer> countList=js.getList("rating.count");
		System.out.println("The count of all the products : "+countList);
		
		for(int i=0;i<idList.size();i++)
		{
			int id=idList.get(i);
			Object price=priceList.get(i);
			Object rate=rateList.get(i);
			int count=countList.get(i);
			
			System.out.println("ID : "+ id + " Price : "+ price + "Rate : "+ rate + "Count : "+ count);
			
		}
	}
}
