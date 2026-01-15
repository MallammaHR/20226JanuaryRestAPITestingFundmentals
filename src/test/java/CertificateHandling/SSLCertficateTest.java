package CertificateHandling;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;

public class SSLCertficateTest 
{
	
	//1.relaxedHTTPSValidation()
	@Test
	public void sslTest() {
		RestAssured.given().log().all()
			.relaxedHTTPSValidation()
			.when()
			.get("https://untrusted-root.badssl.com/")
				.then()
				.assertThat()
					.statusCode(200);
	
	}
	
	//2.config()
	
	@Test
	public void sslWithConfigTest() {
		
		RestAssured.config = RestAssuredConfig.config().sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation());
		
		RestAssured.given().log().all()
						.when()
						.get("https://untrusted-root.badssl.com/")
							.then()
							.assertThat()
								.statusCode(200);
	}
	
}
