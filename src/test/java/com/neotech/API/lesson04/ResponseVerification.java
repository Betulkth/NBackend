package com.neotech.API.lesson04;

import org.junit.Assert;
import org.junit.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ResponseVerification {

	@Test
	public void verifyAllClassesRequest() {

		// 1.Set the base URI
		RestAssured.baseURI = "https://neo-ui.azurewebsites.net/";

		// 2.Request
		RequestSpecification request = RestAssured.given();

		// Add parameter
		// Any element of the request can be specified
		// during the request specification,
		// before we make the call

		request.queryParam("MaxResultCount", 1000);
		// we can overload the param

		// 3.Make the call
		Response response = request.when().get("/api/services/app/Class/GetAll");

		// 4.Response validation

		// validate that response code is 200
		response.then().assertThat().statusCode(200);

		Assert.assertEquals(200, response.statusCode());

		// continue the verification with other fields
		response.then().assertThat().header("Content-Type", "application/json; charset=utf-8");

		// validate the content type is .....
		Assert.assertEquals("application/json; charset=utf-8", response.header("Content-Type"));

		// validate the response body contains Jenkins
		String body = response.body().asString();
		Assert.assertTrue("Jenkins NOT Found", body.contains("Jenkins"));

		// one line
		Assert.assertTrue(response.body().asString().contains("Jenkins"));

	}

}
