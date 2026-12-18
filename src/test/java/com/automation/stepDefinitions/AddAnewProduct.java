package com.automation.stepDefinitions;


import com.automation.base.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

import java.util.HashMap;
import java.util.Map;

import static org.testng.Assert.assertEquals;


public class AddAnewProduct {

    RequestSpecification httpRequest;
    Response response;
    Map<String, Object> mp= new HashMap<>();
    Base a= new Base();

    @Given("I will hit the url for adding products")
    public void i_will_hit_the_url_for_adding_products() {
        httpRequest=RestAssured.given();
    }
    @When("I will pass the data of the product")
    public void i_will_pass_the_data_of_the_product() {

        mp.put("id", 33);
        mp.put("title", "Test Product");
        mp.put("price", 500);
        mp.put("description", "New product");
        mp.put("category", "electronics");
        response = httpRequest
                .header("Content-Type", "application/json")
                .body(mp)
                .post("/products");


       response.prettyPrint();

    }
    @Then("IT should return code for created")
    public void it_should_return_code_for_created() {
        int resCode= response.getStatusCode();
        assertEquals(201,resCode);

    }

}
