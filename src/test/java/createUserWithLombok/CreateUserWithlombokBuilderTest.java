
package createUserWithLombok;

import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.*;

import org.testng.asserts.Assertion;
import io.restassured.response.*;
import io.restassured.path.json.JsonPath;

public class CreateUserWithlombokBuilderTest {

	public static String getRandomEmailId() {
		return "apiautomation" + System.currentTimeMillis() + "@opencart.com";
	}

	@Test
	public void createuserWithLambokWithBuilderTest() {

		RestAssured.baseURI = "https://gorest.co.in";
		UserLombok user = new UserLombok.UserLombokBuilder().name("malluMani").email(getRandomEmailId())
				.gender("female").status("active").build();

		Integer userID = given().log().all()
				.header("authorization", "Bearer b494ef9c3245a2bceb02676490ef443fd79df5d3241d0bd9ebe743eb04fff248")
				.contentType(ContentType.JSON).body(user).when().post("/public/v2/users").then().log().all()
				.assertThat().statusCode(201).extract().path("id");
		System.out.println("The user Id is : " + userID);
		System.out.println("---------------------------------------------------------------------");

		given().log().all()
				.header("authorization", "Bearer 6815a8903ba6980f7236a9625c24085a7fb1e25366947fab62424efb2c336461")
				.when().get("/public/v2/users/" + userID).then().log().all().assertThat().statusCode(200)
				.body("id", equalTo(userID));

	}

	@Test
	public void createuserWithLambokWithBuilderGetterTest() {

		RestAssured.baseURI = "https://gorest.co.in";
		UserLombok user = new UserLombok.UserLombokBuilder().name("malluMani").email(getRandomEmailId())
				.gender("female").status("active").build();

		String name = given().log().all()
				.header("authorization", "Bearer b494ef9c3245a2bceb02676490ef443fd79df5d3241d0bd9ebe743eb04fff248")
				.contentType(ContentType.JSON).body(user).when().post("/public/v2/users").then().log().all()
				.assertThat().statusCode(201).extract().path("name");
		System.out.println("The user Id is : " + name);

		Assert.assertEquals(name, user.getName());

	}

	@Test
	public void createuserWithLambokWithBuilderGetterResponseTest() {

		String emailID = getRandomEmailId();

		RestAssured.baseURI = "https://gorest.co.in";

		UserLombok user = new UserLombok.UserLombokBuilder()
					.name("malluMani")
					.email(getRandomEmailId())
					.gender("female")
					.status("active")
					.build();

		Response response = given().log().all()
				.header("authorization", "Bearer b494ef9c3245a2bceb02676490ef443fd79df5d3241d0bd9ebe743eb04fff248")
				.contentType(ContentType.JSON).body(user)
				.when()
				.post("/public/v2/users");
		System.out.println(user);

		JsonPath js = response.jsonPath();
		Assert.assertEquals(js.getString("name"), user.getName());
		Assert.assertEquals(js.getString("email"), user.getEmail());
		Assert.assertEquals(js.getString("gender"), user.getGender());
		Assert.assertEquals(js.getString("status"), user.getStatus());
		Assert.assertNotNull(js.getString("id"));

	}

	// With setter
	
	@Test
	public void createuserWithLambokWithBuilderSetterResponseTest() {

		String emailID = getRandomEmailId();

		RestAssured.baseURI = "https://gorest.co.in";

		UserLombok user = new UserLombok();
		
			user.setName("tom");
			user.setEmail(emailID);
			user.setGender("male");
			user.setStatus("inactive");

		Response response = given().log().all()
				.header("authorization", "Bearer b494ef9c3245a2bceb02676490ef443fd79df5d3241d0bd9ebe743eb04fff248")
				.contentType(ContentType.JSON).body(user)
				.when()
				.post("/public/v2/users");
		System.out.println(response.then().log().all());
		response.prettyPrint();
		
		
		JsonPath js = response.jsonPath();
		Assert.assertEquals(js.getString("name"), user.getName());
		Assert.assertEquals(js.getString("email"), user.getEmail());
		Assert.assertEquals(js.getString("gender"), user.getGender());
		Assert.assertEquals(js.getString("status"), user.getStatus());
		Assert.assertNotNull(js.getString("id"));
		//Assert.assertTrue((user.response).getid() > 0);

	}
	
	
	//with setter using the builder pattern
	@Test
	public void createuserWithLambokWithBuilderBulderSetterResponseTest() {

		String emailID = getRandomEmailId();

		RestAssured.baseURI = "https://gorest.co.in";

		UserLombok user = new UserLombok.UserLombokBuilder()
				.name("Lidia")
				.email(emailID)
				.gender("female")
				.status("active")
				.build();
		Response response = given().log().all()
				.header("authorization", "Bearer b494ef9c3245a2bceb02676490ef443fd79df5d3241d0bd9ebe743eb04fff248")
				.contentType(ContentType.JSON).body(user)
				.when()
				.post("/public/v2/users");
		response.prettyPrint();
		System.out.println(response.then().log().all());
		
		
		JsonPath js =  response.jsonPath();
		
		Assert.assertEquals(js.getString("name"), user.getName());
		Assert.assertEquals(js.getString("email"), user.getEmail());
		Assert.assertEquals(js.getString("status"), user.getStatus());
		Assert.assertNotNull(js.getInt("id"));
		

	
		

	}
}
