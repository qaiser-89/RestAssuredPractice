package getAPITestsWithBDD;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.io.File;
import java.io.IOException;
import java.lang.System.Logger;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.Reporter;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateANewUser {
	
	@Test
	public void createNewUserWithJsonStringTest()
	{
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		given().log().all()
			.header("Authorization", "Bearer 98027737e7ae4f35eab1bfbb86c21b7c4144d1669b44bd6e45423770e6b9fcd4")
			.contentType(ContentType.JSON)
			.body("{\n"
					+ "    \"name\": \"Eleanore58\",\n"
					+ "    \"email\": \"apilean733@hotmail.com\",\n"
					+ "    \"gender\": \"male\",\n"
					+ "    \"status\": \"active\"\n"
					+ "}")
			.when()
				.post("/public/v2/users")
			.then().log().all()
				.assertThat()
				.statusCode(201);
	}
	
	@Test
	public void createNewUserWithJsonFileTest()
	{
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		given().log().all()
			.header("Authorization", "Bearer 98027737e7ae4f35eab1bfbb86c21b7c4144d1669b44bd6e45423770e6b9fcd4")
			.contentType(ContentType.JSON)
			.body(new File("./src/test/resource/jsons/CreateUser.json"))
			.when()
				.post("/public/v2/users")
			.then().log().all()
				.assertThat()
				.statusCode(201);
	}
	
	public String generateRandomEmail()
	{
		return "automating"+System.currentTimeMillis()+"@email.com";
	}
	
	@Test
	public void createNewUserWithRandomEmailGeneratedTest()
	{
		String emailId =	generateRandomEmail();
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		given().log().all()
			.header("Authorization", "Bearer 98027737e7ae4f35eab1bfbb86c21b7c4144d1669b44bd6e45423770e6b9fcd4")
			.contentType(ContentType.JSON)
			.body("{\n"
					+ "    \"name\": \"Eleanore58\",\n"
					+ "    \"email\": \""+emailId+"\",\n"
					+ "    \"gender\": \"male\",\n"
					+ "    \"status\": \"active\"\n"
					+ "}")
			.when()
				.post("/public/v2/users")
			.then().log().all()
				.assertThat()
				.statusCode(201);
	}
	
	@Test
	public void createNewUserWithJsonFileWithStringReplacement() throws IOException
	{
		String emailId =	generateRandomEmail();
		
		
		//converting the raw JSON content to String
		String rawjson = new  String(Files.readAllBytes(Paths.get("./src/test/resource/jsons/CreateUserWIthEmailReplacement.json")));
		
		String updatedJson = rawjson.replace("{{email}}", emailId);
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		given().log().all()
			.header("Authorization", "Bearer 98027737e7ae4f35eab1bfbb86c21b7c4144d1669b44bd6e45423770e6b9fcd4")
			.contentType(ContentType.JSON)
			.body(updatedJson)
			.when()
				.post("/public/v2/users")
			.then().log().all()
				.assertThat()
				.statusCode(201);
		
	}
	
	@Test
	public void createNewUserWithJsonFileWithStringReplacementFetchingId() throws IOException
	{
		String emailId =	generateRandomEmail();
		
		
		//converting the raw JSON content to String
		String rawjson = new  String(Files.readAllBytes(Paths.get("./src/test/resource/jsons/CreateUserWIthEmailReplacement.json")));
		
		String updatedJson = rawjson.replace("{{email}}", emailId);
		
		RestAssured.baseURI = "https://gorest.co.in";
		
	Integer userid = given().log().all()
			.header("Authorization", "Bearer 98027737e7ae4f35eab1bfbb86c21b7c4144d1669b44bd6e45423770e6b9fcd4")
			.contentType(ContentType.JSON)
			.body(updatedJson)
			.when()
				.post("/public/v2/users")
			.then().log().all()
				.assertThat()
				.statusCode(201)
					.extract().path("id");
	System.out.println("user id is: "+userid);
		
	}

}
