package com.neotech.API.review;

import org.hamcrest.Matchers;
import org.junit.Test;

import com.neotech.utils.APIConstants;
import com.neotech.utils.APIGlobalVariables;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Method;

public class POST_CreateClass {

	@Test
	public void createClassTest() {
		
		RestAssured.baseURI = APIConstants.BASE_URI;
		
		String payload = "{\n"
				+ "  \"name\": \"API\",\n"
				+ "  \"description\": \"API Class\",\n"
				+ "  \"instructor\": \"Emrah\",\n"
				+ "  \"instructorEmail\": \"emrah@neotech.com\",\n"
				+ "  \"term\": \"Fall Term\",\n"
				+ "  \"credits\": 5\n"
				+ "}";
		
		System.out.println(payload);
		
		RestAssured
			.given()
				.auth().oauth2(APIGlobalVariables.token)
				.contentType(ContentType.JSON)
				.body(payload)
			.when()
				//.post(APIConstants.CREATE_CLASS_ENDPOINT)
				.request(Method.POST, APIConstants.POST_CREATE_CLASS_ENDPOINT)
				.prettyPeek()
			.then()
				.assertThat().statusCode(200)
			.and()
				.assertThat().body("result.name", Matchers.equalTo("API"))
			.and()
				.assertThat().body("result.instructor", Matchers.is("Emrah"));

	}
}
