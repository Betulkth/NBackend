package com.neotech.steps;

import org.hamcrest.Matchers;

import com.neotech.utils.APIConstants;
import com.neotech.utils.APIGlobalVariables;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class CreateClassSteps {

	RequestSpecification request;
	Response response;
	
	@Given("I create a post request")
	public void i_create_a_post_request() {
	 
		RestAssured.baseURI = APIConstants.BASE_URI;
		request = RestAssured.given();
		
	}
	
	
	@Given("I provide the create a class body information")
	public void i_provide_the_create_a_class_body_information() {
	   
		String payload = "{\r\n"
				+ "  \"name\": '" + APIGlobalVariables.className + "',\r\n"
				+ "  \"description\": '" + APIGlobalVariables.description + "',\r\n"
				+ "  \"instructor\": '" + APIGlobalVariables.instructor + "',\r\n"
				+ "  \"instructorEmail\": '" + APIGlobalVariables.instructorEmail + "',\r\n"
				+ "  \"term\": '" + APIGlobalVariables.term + "',\r\n"
				+ "  \"credits\": " + APIGlobalVariables.credits + "\r\n"
				+ "}";
		
		request.body(payload);
		System.out.println(payload);
	
	}
	
	@Given("I provide the header information for create class")
	public void i_provide_the_header_information_for_create_class() {
	   
		request.contentType(ContentType.JSON);
	}
	
	
	@When("I make a POST request to create a class endpoint")
	public void i_make_a_post_request_to_create_a_class_endpoint() {
	   
		response = request.when().auth().oauth2(APIGlobalVariables.token).post(APIConstants.POST_CREATE_CLASS_ENDPOINT);
		response.prettyPeek();
		
	}
	
	@Then("I validate the status code is {int} for create a class")
	public void i_validate_the_status_code_is_for_create_a_class(Integer statusCode) {
	 
		response.then().assertThat().statusCode(statusCode);
	}
	
	
	@Then("I validate that the name in the response is same with body request")
	public void i_validate_that_the_class_id_in_the_response_is_same_with_body_request() {
	    
		response.then().assertThat().body("result.name", Matchers.equalTo(APIGlobalVariables.className));
		
	}
	
}
