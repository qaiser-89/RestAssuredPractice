package getAPITestsWithBDD;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class GetUsersWIthPathParameters 
{
	@BeforeMethod
	public void setUp()
	{
		RestAssured.baseURI = "https://gorest.co.in";
	}
//In Path param we can give any name and use its value but in url we will same name but in {}
	@Test
	public void getUsersWithPathParam()
	{
		given().log().all()
			.header("Authorization", "Bearer 6cf129a68e33f8cd82c3101dd3d480751940cb3fb932e10fe2cf2de3555714b5")
			.pathParam("userId", 7664170)
		.when()
			.get("/public/v2/users/{userId}/posts")
		.then()
			.statusCode(200)
			.and()
			.contentType(ContentType.JSON)
			.assertThat()
				.statusCode(200)
				.body("title", hasItem("Argumentum beatae sperno crux tamquam perferendis."));
	}
	
	
//same test with dataprovider if we need to run the test with data provider and multiple times
	
	@DataProvider
	public Object [][] dataSetUp(){
		return new Object [][] {
			{7664170,"Argumentum beatae sperno crux tamquam perferendis."},
			{7664170, "Demonstro vulnus supellex avarus suus arx vulgo."},
		};
	}
	
	@Test(dataProvider = "dataSetUp")
	public void getUsersWithPathParam2(int userId, String title)
	{
		given().log().all()
		.header("Authorization", "Bearer 6cf129a68e33f8cd82c3101dd3d480751940cb3fb932e10fe2cf2de3555714b5")
		.pathParam("userId", userId)
	.when()
		.get("/public/v2/users/{userId}/posts")
	.then().log().all()
		.statusCode(200)
		.and()
		.contentType(ContentType.JSON)
		.assertThat()
			.statusCode(200)
			.body("title", hasItem("Argumentum beatae sperno crux tamquam perferendis."));


	}
	
	

	
}
