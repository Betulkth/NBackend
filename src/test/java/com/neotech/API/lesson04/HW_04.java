package com.neotech.API.lesson04;

import org.junit.Test;

import com.neotech.utils.APIConstants;
import com.neotech.utils.APIGlobalVariables;

import io.restassured.RestAssured;

public class HW_04 {
	
	// Try to create a class using the post request
	// Check swagger to see what CreateClass request needs
	
	@Test
	public void createClassTest() {
		
		RestAssured.baseURI = APIConstants.BASE_URI;
		
		String payload = "{\r\n"
				+ "  \"name\": \"API_Framework\",\r\n"
				+ "  \"description\": \"Beckend\",\r\n"
				+ "  \"instructor\": \"Sabah\",\r\n"
				+ "  \"instructorEmail\": \"sabah@gmail.com\",\r\n"
				+ "  \"term\": \"spring\",\r\n"
				+ "  \"credits\": 10\r\n"
				+ "}";
		
	//	String token = generateToken();
		
		RestAssured.given()
		.headers("Content-Type", "application/json")
		.auth().oauth2(APIGlobalVariables.token)
		.body(payload)
		.when().post("/api/services/app/Class/Create")
		.prettyPeek()
		.then().assertThat().statusCode(200);
		
	}
	
	
	
	private String generateToken()
	{
		
		RestAssured.baseURI = APIConstants.BASE_URI;
		
		String payload = "{\r\n"
				+ "  \"userNameOrEmailAddress\": \"Tester\",\r\n"
				+ "  \"password\": \"Student@Neo\",\r\n"
				+ "  \"rememberClient\": true\r\n"
				+ "}";
		
		return RestAssured.given()
			.header("Content-Type", "application/json")
			.body(payload)
			.when().post(APIConstants.GENERATE_TOKEN_ENDPOINT)
		//	.prettyPeek()
			.getBody().jsonPath().getString("result.accessToken");
	}
	
	
	
	
	
	
	
}
