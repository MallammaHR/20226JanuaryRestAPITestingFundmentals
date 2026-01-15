package getFakeStoreAPI;

import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import getFakeStoreAPI.FakeUser.Address;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class FakeUSerTestWithBuiderPatternClass {
	@Test
	public void creatFakeUserTestWithBuildetPatternTest()
	{
		RestAssured.baseURI = "https://fakestoreapi.com";
		
		Address.Geolocation geolocation = new Address.Geolocation.GeolocationBuilder()
				.lat("-90.86")
				.longitude("106.5")
				.build();
		
		FakeUser.Address address = new Address.AddressBuilder()
				.city("Banaglore")
				.street("new road street")
				.number(486)
				.zipcode("12926-3874")
				.geolocation(geolocation)
				.build();
		
		FakeUser.Name name = new FakeUser.Name.NameBuilder()
				.firstname("Taanu")
				.lastname("Shetty")
				.build();
		
		FakeUser fakeuser = new FakeUser.FakeUserBuilder()
				.email("saanvi123@mail.com")
				.password("saanu1234")
				.phone("1-570-236-7033")
				.username("saanvitesting")
				.address(address).name(name).build();
		Response response = given().log().all().contentType(ContentType.JSON).body(fakeuser).when().post("/users")
				.then().log().all().statusCode(201).extract().response();

	}
}