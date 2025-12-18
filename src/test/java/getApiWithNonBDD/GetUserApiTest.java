package getApiWithNonBDD;

import java.util.Iterator;
import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetUserApiTest 
{
	@Test
	public void getAllContacts()
	{
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
		
		RequestSpecification request =	RestAssured.given();
		request.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTNmMzE5MjRjYzdlZTAwMTU0YzRiZTkiLCJpYXQiOjE3NjU5NjA2MTJ9.k40ES8sboM5e--hJkaea0apAsOtxJ1kE-5IpDQ8iDx0");
		
		Response response =	request.get("/contacts");
		System.out.println(response.statusCode());
		System.out.println(response.statusLine());
		response.prettyPrint();
		
		Headers headers =	response.headers();
		
		List<Header> headerslist =	headers.asList();
		
		for(Header e : headerslist)
		{
			String name = e.getName();
			String value = e.getValue();
			System.out.println(name+":"+value);
		}
	}
	

}
