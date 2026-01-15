package GETAPITESTWithBDD;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import io.restassured.response.Response;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import java.util.*;




public class GetSingleUserWithPathParameter {
	
	@BeforeMethod
	public void setup() {
		RestAssured.baseURI ="https://gorest.co.in";
	}

	@Test
	public void getUserPostWithParamterTest() {
		
		given().log().all()
			.header("authorization","Bearer 6df6cfacff2b993f89a466a5f3888ab7e9840e54ca6b867a460e28b48f3c6379")
				.pathParam("userId", 7664143)
					.when()
						.get("/public/v2/users/{userId}/posts")
							.then().log().all()
								.statusCode(200)
									.and()
										.body("title", hasItem("Truculenter bis celo cognatus vulgo compello contabesco."));
		
	}
}
