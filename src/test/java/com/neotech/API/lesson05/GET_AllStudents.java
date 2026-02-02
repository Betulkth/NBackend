package com.neotech.API.lesson05;

import org.hamcrest.Matchers;
import org.junit.Test;

import com.neotech.utils.APIConstants;
import com.neotech.utils.APIGlobalVariables;

import io.restassured.RestAssured;

public class GET_AllStudents {

	// For get all students we need auth(token)
	
	@Test
	public void getAllStudents() {
		
		RestAssured.baseURI = APIConstants.BASE_URI;
		
		RestAssured.given()
//		.header("Authorization", "Bearer " + APIGlobalVariables.token);
		.auth().oauth2(APIGlobalVariables.token) // short way only for token needed
	//	.queryParam("MaxResultCount", 1000)
		.when()
		.get(APIConstants.GET_ALL_STUDENTS_ENDPOINT)
		.prettyPeek() // gette response yazdirmak  zorunlu degil??
		.then()
		.assertThat().statusCode(200)
		.and()
		.body("result.totalCount", Matchers.equalTo(150))
		.and()
		.body("result.items.size()", Matchers.is(10));
		
		
		
	}
	
	
	
	
	
	
	
}
