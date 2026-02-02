package com.neotech.API.review;

import org.hamcrest.Matchers;
import org.junit.Assert;
import org.junit.Test;

import com.neotech.utils.APIConstants;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GETOneClass {

	@Test
	public void getOneClassTest() {

		RestAssured.baseURI = APIConstants.BASE_URI;

		RequestSpecification request = RestAssured.given();

		request.pathParam("Id", 548);

		Response response = request.when().get(APIConstants.GET_SINGLE_CLASS_ENDPOINT);

		// response.prettyPeek();

		System.out.println(response.getStatusCode());
		System.out.println(response.statusLine());

		response.then().assertThat().statusCode(200);

		System.out.println("------------------------------------------------");
		System.out.println(response.getHeaders());
		System.out.println("Server ------> " + response.getHeader("Server"));
		System.out.println("------------------------------------------------");

		System.out.println(response.asPrettyString());

		response.then().assertThat().body("result.instructor", Matchers.is("John"));

		// int id = response.body().jsonPath().getInt("result.id");
		String desc = response.body().jsonPath().getString("result.description");
		Assert.assertEquals("Python/Java", desc);

	}
}
