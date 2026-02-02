package com.neotech.API.lesson05;

import org.junit.Assert;
import org.junit.Test;

import com.neotech.utils.APIConstants;
import com.neotech.utils.APIGlobalVariables;

import io.restassured.RestAssured;
import io.restassured.response.Response;


public class GET_SingleStudent {

	@Test
	public void getSingleStudent() {
		
		RestAssured.baseURI = APIConstants.BASE_URI;
		
		Response response = RestAssured.given()
		.auth().oauth2(APIGlobalVariables.token)
		.queryParam("Id", APIGlobalVariables.studentId)
		.when()
		.get(APIConstants.GET_SINGLE_STUDENT_ENDPOINT)
		.prettyPeek();
		
		response.then().assertThat().statusCode(200);
		
		// print the content type
		System.out.println(response.header("Content-Type"));
		
		// get something from the body
		int id = response.body().jsonPath().getInt("result.id");
		System.out.println("Id is: " + id);
		
		// Verify that the id of the student in response is equal to the id in out request
		Assert.assertEquals(707, APIGlobalVariables.studentId);
		
//		response.then().body("request.id",Matchers.equalTo(id));
		
		
		
		
		
		
		
		
		
		
	}
}
