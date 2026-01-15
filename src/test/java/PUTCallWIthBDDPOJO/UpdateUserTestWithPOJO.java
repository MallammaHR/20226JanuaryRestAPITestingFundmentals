package PUTCallWIthBDDPOJO;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateUserTestWithPOJO {

    public static String getRandomEmailID() {
        return "apiautomation" + System.currentTimeMillis() + "@opencart.com";
    }

    //1.post
    @Test
    public void updateUserTest() {

        RestAssured.baseURI = "https://gorest.co.in";

		
		User user = new User("Tom444",getRandomEmailID(),"male","inactive");
		
		Integer userID =given().log().all()
			.contentType(ContentType.JSON)
				.header("Authorization","Bearer 7a554e02ab9dcc44b0fb3120bbe0a85f2d88310cfc85fba49b272c4d7bc0ec76")
				.body(user)
					.when()
						.post("/public/v2/users")
							.then().log().all()
								.assertThat()
									.statusCode(201)
										.extract()
										.path("id");
        System.out.println("The user-ID is : "+userID);
        System.out.println("---------------------------------------------------------");

        //2.GET	
        given().log().all()
            .header("authorization", "Bearer 7a554e02ab9dcc44b0fb3120bbe0a85f2d88310cfc85fba49b272c4d7bc0ec76")
        .when()
            .get("/public/v2/users/" + userID)
        .then().log().all()
            .statusCode(200)
            .body("id", equalTo(userID));
        
        
        //3.PUT
        
        user.setName("Seema Automation");//here i am not creating the object since its is single call and i am using the same single call
        user.setStatus("active");
        given().log().all()
        .contentType(ContentType.JSON)
        	.header("Authorization","Bearer 7a554e02ab9dcc44b0fb3120bbe0a85f2d88310cfc85fba49b272c4d7bc0ec76")
        	.body(user)
        .when()
        	.put("/public/v2/users/" + userID)
        .then().log().all()
        	.assertThat()
        	.statusCode(200)
        	.body("id",equalTo(userID))
        	.body("name",equalTo(user.getName()))
        	.body("status",equalTo(user.getStatus()));
        
        //4.GET
        given().log().all()
		.header("Authorization","Bearer 7a554e02ab9dcc44b0fb3120bbe0a85f2d88310cfc85fba49b272c4d7bc0ec76")
		.when()
		.get("/public/v2/users/" + userID)
		.then().log().all()
		.statusCode(200)
		.body("id",equalTo(userID));
		
		        
    }
}
