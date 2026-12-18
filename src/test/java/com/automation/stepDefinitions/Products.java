
package com.automation.stepDefinitions;

import com.automation.base.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static org.testng.Assert.assertEquals;

public class Products extends Base {

    RequestSpecification httpRequest;
    Response response;

    @Given("I hit the url of get product api endpoints")
    public void I_hit_the_url_of_get_product_api_endpoints() {

        httpRequest = RestAssured.given();
    }

    @When("I pass url of products in the request")
    public void i_pass_url_of_products_in_the_request() {

        response = httpRequest.get("products");

        System.out.println("API HIT SUCCESSFULLY");

        //System.out.println(response.body());
        response.prettyPrint();
        //System.out.println(response.asString());
    }

    @Then("I receive the status code success")
    public void i_receive_the_status_code_success() {

        int resCode = response.getStatusCode();

        assertEquals(resCode, 200);
    }
}
