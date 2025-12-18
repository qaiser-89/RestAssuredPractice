package getAPITestsWithBDD;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;


public class GoRestAPITests {
	
	
	@BeforeMethod
	public void setUp()
	{
		RestAssured.baseURI ="https://gorest.co.in";

	}
	@Test	public void getAUserAndVerifyingBodyAttributes()
	{
		Response response= 
			given()
			.header("Authorization","Bearer 98027737e7ae4f35eab1bfbb86c21b7c4144d1669b44bd6e45423770e6b9fcd4")
		.when()
		 	.get("/public/v2/users/8228736");
		 
		System.out.println("Status Code is"+response.statusCode());
		System.out.println("Status Code is"+response.statusLine());
		
		response.prettyPrint();
//fetching the json path of the response body!!!!
		JsonPath jp= response.jsonPath();
//fetching the id from response we will use the same variable what we are getting from each attribute from body like int, string
		int userIdFromResponseBody=	jp.getInt("id");
		System.out.println(userIdFromResponseBody);
		
//Fetching the name and validating that
		String	nameFromBody	=jp.getString("name");
		System.out.println(nameFromBody);
		Assert.assertEquals(nameFromBody, "Mr. Devadatt Patil");
		
//Fetching the name and validating that
				String	statusFromBody	=jp.getString("status");
				System.out.println(statusFromBody);
				Assert.assertEquals(statusFromBody, "inactive");
	}
	
	
	@Test	public void getAllUsersAndVerifyingArrayResponse()
	{
		Response response= 
			given()
			.header("Authorization","Bearer 6cf129a68e33f8cd82c3101dd3d480751940cb3fb932e10fe2cf2de3555714b5")
		.when()
		 	.get("/public/v2/users");
		 
		System.out.println("Status Code is"+response.statusCode());
		System.out.println("Status Code is"+response.statusLine());
		
		response.prettyPrint();
		JsonPath jPath=response.jsonPath();
		
		List<Integer> listOfIdFromResponse = jPath.getList("id");
		System.out.println(listOfIdFromResponse);
	}

}
