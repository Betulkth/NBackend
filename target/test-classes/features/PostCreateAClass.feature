@CreateAClass
Feature: Create a class
         This feature will create a class and validate its data
         
         Background:
         Given I create a post request
         And I provide the create a class body information
         And I provide the header information for create class
         
         Scenario: Create and validate class data
         When I make a POST request to create a class endpoint
         Then I validate the status code is 200 for create a class
         And I validate that the name in the response is same with body request
         
         

