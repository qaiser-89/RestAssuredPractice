package getAPITestsWithBDD;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class ContactsAPIClass {
	
	@BeforeTest
	public void setUp() 
	{
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
	}
	
	@Test
	public void getAllContacts()
	{
		given().log().all()
			.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTNmMzE5MjRjYzdlZTAwMTU0YzRiZTkiLCJpYXQiOjE3NjU3NDkxMzh9.0p6UEGSmZ-sSIYaIlV5hfOIfIrLPA73XgYCj8OTDx28")
		.when()
			.get("/contacts")
		.then().log().all()
			.assertThat().statusCode(200)
			.and().contentType(ContentType.JSON);
	}
	
	@Test
	public void getAllContactsWithWrongToken()
	{		
		given().log().all()
			.header("Authorization","Bearer Test")
		.when()
			.get("/contacts")
		.then().log().all()
			.assertThat().statusCode(401)
			.and().contentType(ContentType.JSON);
	}
	
	@Test
	public void verifyingErrorWithWrongToken()
	{		
		String errorMessage =given().log().all()
			.header("Authorization","Bearer Test")
		.when()
			.get("/contacts")
		.then().extract().path("error");
		
		System.out.println(errorMessage);
		Assert.assertEquals(errorMessage, "Please authenticate.");
	}
}
