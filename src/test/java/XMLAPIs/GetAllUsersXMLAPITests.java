package XMLAPIs;



import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import io.restassured.RestAssured;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class GetAllUsersXMLAPITests 
{
	@Test
	public void getAllUsersTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		Response response = RestAssured.given().log().all()
			.when()
			.get("/public/v2/users.xml");
		
		String responseBody  = response.getBody().asString();
		
		//create the object of XML-path
		XmlPath  xmlPath = new XmlPath(responseBody);
		
		//fetching the data
		String objType = xmlPath.getString("Object.@type");
		System.out.println(objType);
		Assert.assertEquals(objType,"array");
		System.out.println("---------------------------------------------");
		//fetch
		List<String> idTypeList =  xmlPath.getList("Objects.object.id.@type");
		System.out.println("Id-Lists are : "+idTypeList);
		for (String e : idTypeList) {
			System.out.println(e);
			Assert.assertEquals(e, "integer");
		}
		System.out.println("---------------------------------------------");
		
		List<Integer> idList = xmlPath.getList("Objects.object.id");
		System.out.println(idList);
		System.out.println("---------------------------------------------");
		List<String> nameList = xmlPath.getList("Objects.object.name");
		System.out.println(nameList);
		for (String e : nameList) {
			System.out.println(e);
			Assert.assertNotNull(e);
		}
		
		System.out.println("---------------------------------------------");
		
		List<String> emailList = xmlPath.getList("Objects.object.email");
		System.out.println(emailList);
		
		System.out.println("---------------------------------------------");
		
		List<String> genderList = xmlPath.getList("Objects.object.gender");
		System.out.println(genderList);
		
		System.out.println("---------------------------------------------");
		
		List<String> statusList = xmlPath.getList("Objects.object.status");
		System.out.println(statusList);
		
		
		System.out.println("*****************************************************************************************************************");
	}
	
	@Test
	public void getAllUsersTestWIthXMLdeserialization() {
		
	RestAssured.baseURI = "https://gorest.co.in";
	
	Response response = RestAssured.given().log().all()
						.when()
						.get("/public/v2/users.xml");
	
	String responseBody=response.getBody().asString();
	//xml to Pojo:Deserialization
	
	XmlMapper mapper = new XmlMapper();
	
	try {
		UserData userData = mapper.readValue(responseBody, UserData.class);
		
		System.out.println("id list : "+userData.getObjects().get(0).getId().getValue());
		System.out.println("name list : "+userData.getObjects().get(0).getName());
		System.out.println("name list : "+userData.getObjects().get(0).getEmail());
		System.out.println("name list : "+userData.getObjects().get(0).getStatus());
		
		
		System.out.println("Objects Type : "+userData.getType());
		System.out.println("id type  : " +userData.getObjects().get(0).getId().getType() );
		
		
		
		System.out.println();
		
	} catch (JsonMappingException e) {
		
		e.printStackTrace();
	} catch (JsonProcessingException e) {
	
		e.printStackTrace();
	}
	
	
	}
	
}
