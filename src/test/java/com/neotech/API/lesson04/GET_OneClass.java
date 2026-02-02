package com.neotech.API.lesson04;

import org.junit.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

//import org.hamcrest.Matchers.*;
// or you can import the static methods you need

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.endsWith;

public class GET_OneClass {

	@Test
	public void getOneClassTest() {

		// 1.Set the base URI
		RestAssured.baseURI = "https://neo-ui.azurewebsites.net/";

		// 2.Request
		RequestSpecification request = RestAssured.given();

		// Setting a path parameter
		request.pathParam("Id", 563);
		
		// 3.Make the call
		Response response = request.when().get("/api/services/app/Class/Get/{Id}");
		
	// same
	//	Response response = request.when().get("/api/services/app/Class/Get/563");
		
		System.out.println("Status Line: " + response.getStatusLine());
		
		
		// 4.Verify the status code instead of print
		response.then().assertThat().statusCode(200);
		response.prettyPeek();
		
		// Assert Using Hamcrest Library
		
		response.then().assertThat().body("result.name", equalTo("Jenkins2.5"));
		response.then().assertThat().body("result.description", containsString("Aviation"));
		response.then().assertThat().body("result.instructorEmail", endsWith("aviation.com"));
		
		
		
		
		
		
		
		
		
		
	}

}
