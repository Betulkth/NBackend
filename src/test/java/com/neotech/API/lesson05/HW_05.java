package com.neotech.API.lesson05;

import org.hamcrest.Matchers;
import org.junit.Test;

import com.neotech.utils.APIConstants;
import com.neotech.utils.APIGlobalVariables;

import io.restassured.RestAssured;

public class HW_05 {

//		Get a Class
//		    ENDPOINT -> /api/services/app/Class/Get/{Id}

	@Test
	public void getOneClass() {
		
		RestAssured.baseURI = APIConstants.BASE_URI;
		
		RestAssured.given()
		.pathParam("Id", APIGlobalVariables.classId)
		.when()
		.get(APIConstants.GET_SINGLE_CLASS_ENDPOINT).prettyPeek()
		.then().assertThat().statusCode(200)
		.and().body("result.id", Matchers.is(APIGlobalVariables.classId));
		
		
	}
	
	
//		Create a Class
//		    ENDPOINT -> /api/services/app/Class/Create
//
//		Update a Class
//		    ENDPOINT -> /api/services/app/Class/Update
//
//		Delete a Class
//		    ENDPOINT -> /api/services/app/Class/Delete
}
