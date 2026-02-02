package com.neotech.API.lesson04;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class GET_AllClasses {

	public static void main(String[] args) {
		
		// Method(GET) - BaseURL - EndPoint - Parameters(if any)
		
		// 1. Set the Base URI
		RestAssured.baseURI = "https://neo-ui.azurewebsites.net/";
		System.out.println(RestAssured.baseURI);
		
		System.out.println("--------------------------------------");
		
		// [GIVEN]
		
		// 2. Building a request: Method(GET) - BaseURL - EndPoint - Parameters(if any)
		RequestSpecification request = RestAssured.given();
		
		// any parameter, auth would need to be specified here
		
		
		// [WHEN]
		
		// 3. Send the request to the endpoint and get the response back
		Response response = request.when().get("/api/services/app/Class/GetAll");
		
		System.out.println(response.statusCode());
    	//System.out.println(response.getStatusCode());  -> same
		System.out.println("--------------------------------------");
		
		// Get Headers Key-Value pairs
		
		System.out.println(response.getHeaders());
		
		System.out.println("--------------------------------------");
		
		// We can create an object and work with it
		// Headers headers = response.getHeaders();
		
		// We can get a particular header
		String contentType = response.getHeader("Content-Type");
		System.out.println(contentType);
		
		System.out.println("--------------------------------------");
		
		
		// How we can deal with response body?
		
		ResponseBody body = response.getBody();
		
		System.out.println(body.asString());
		
		System.out.println("--------------------------------------");
		
		System.out.println(body.asPrettyString());
		
		System.out.println("--------------------------------------");
		
		// Prints response directly -> Only brings that default 10 results
		System.out.println(response.prettyPrint());
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
