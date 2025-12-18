package getAPITestsWithBDD;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;


public class GetUsersWithQueryParameters 
{
	
	@BeforeMethod
	public void setUp()
	{
		
		RestAssured.baseURI = "https://gorest.co.in";		
	}
	
	@Test
	public void getUsersWithQueryParam()
	{
		given().log().all()
			.header("Authorization", "Bearer 6cf129a68e33f8cd82c3101dd3d480751940cb3fb932e10fe2cf2de3555714b5")
			.queryParam("name", "naveen")
			.queryParam("status", "acitive")
		.when()
			.get("/public/v2/users")
		.then().log().all()
			.statusCode(200)
			.and()
			.contentType(ContentType.JSON);			
	}
	
	@Test
	public void getUsersWithQueryParamWithHashMap()
	{
		Map<String, String> queryParams= new HashMap<String, String>();
		queryParams.put("name", "Naveen");
		queryParams.put("status", "active");
		
		given().log().all()
			.header("Authorization", "Bearer 6cf129a68e33f8cd82c3101dd3d480751940cb3fb932e10fe2cf2de3555714b5")
			.queryParams(queryParams)
		.when()
			.get("/public/v2/users")
		.then().log().all()
			.statusCode(200)
			.and()
			.contentType(ContentType.JSON);			
	}

}
