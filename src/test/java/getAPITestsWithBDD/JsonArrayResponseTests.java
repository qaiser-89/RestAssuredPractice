package getAPITestsWithBDD;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class JsonArrayResponseTests 
{
	
	@Test
	public void GetUsersWithJsonArrayPathValidation()
	{
		RestAssured.baseURI = "https://fakestoreapi.com";		
		
		Response response =	given()
		.when()
			.get("/products");
	
		JsonPath jPath = response.jsonPath();
		
		List<Integer> listOfId = jPath.getList("id");
		List<Double> listOfPrices = jPath.getList("price");
		
		System.out.println("Id is: "+listOfId+"	Price list is: "+listOfPrices ) ;
		
		List<Double> listOfrate = jPath.getList("rating.rate");
		System.out.println("rate from response array is:  "+listOfrate);
		
		List<Integer> listOfCount = jPath.getList("rating.count");
		System.out.println("Count from response array is:  "+listOfCount);
		
	}
	@Test
	public void GetUsersWithJsonArrayPathValidationUsingForLoop()
	{
		RestAssured.baseURI = "https://fakestoreapi.com";		
		
		Response response =	given()
		.when()
			.get("/products");
	
		JsonPath jPath = response.jsonPath();
		
		List<Integer> listOfId = jPath.getList("id");
		List<Double> listOfPrices = jPath.getList("price");
		
		
		
		List<Double> listOfrate = jPath.getList("rating.rate");
		
		
		List<Integer> listOfCount = jPath.getList("rating.count");
		
		for(int i=0; i<listOfId.size(); i++)
		{
			int id=listOfId.get(i);
			Object price = listOfPrices.get(i);
			Object rate = listOfrate.get(i);
			Object count = listOfCount.get(i);
		
			System.out.println("id is :"+id+"  price is"+price+"  rate is: "+rate+"  and lastly count is: "+count);
		}
		
	}
	
	

}
