package JaywayJSONPathConcepts;

import static io.restassured.RestAssured.given;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.ReadContext;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class FakeProductAPITest {
	@Test
	public void getProductAPIJsonTest() {
		RestAssured.baseURI = "https://fakestoreapi.com";

		Response response = given().log().all().when().get("/products");

		String responseBody = response.getBody().asString();
		response.prettyPrint();
		System.out.println("The response body is : " + responseBody);

		ReadContext rdx = JsonPath.parse(responseBody);

		// fetch single Attribute
		List<Integer> allIDs = rdx.read("$[*].id");
		System.out.println("All IDs size : " + allIDs.size());

		// fetch two attribute
		List<Map<String, Object>> idTitleList = rdx.read("$[*].['id','title']");
		System.out.println("id-title lists : " + idTitleList);
		System.out.println("id-list size  : " + idTitleList.size());

		for (Map<String, Object> e : idTitleList) {
			int id = (Integer) e.get("id");
			String title = (String) e.get("title");
			System.out.println("ID : " + id);
			System.out.println("Title : " + title);

			System.out.println("------------------------------------------------------------");
			// fetch 3-attributes
			List<Map<String, Object>> threeAttList = rdx.read("$[*].['id','title','category']");
			System.out.println(threeAttList);
			System.out.println(threeAttList.size());

			for (Map<String, Object> map : idTitleList) {

				int id1 = (Integer) map.get("id");
				String title1 = (String) map.get("title");
				String Category = (String) map.get("category");

				System.out.println("Ids : " + id1);
				System.out.println("Titles : " + title1);
				System.out.println("Category  : " + Category);

				System.out.println("------------------------------------------------------------");

				// fetch rating.rate
				// $[*].rating.rate

				List<Number> rateList = rdx.read("$[*].rating.rate");
				System.out.println("RatingList : " + rateList.size());
				System.out.println(rateList);

				for (Number d2 : rateList) {
					System.out.println(d2);

				}
				
				
				System.out.println("------------------------------------------------------------");
				
				
				//$[?(@.category == 'jewelery')].id
				
				//$[?(@.category == 'jewelery')].title
				
				//$[?(@.category == 'jewelery')].['id','title']

			}

		}

	}

}
