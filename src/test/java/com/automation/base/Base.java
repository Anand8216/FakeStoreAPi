package com.automation.base;

import io.restassured.RestAssured;

public class Base {

    public Base() {
        RestAssured.baseURI = "https://fakestoreapi.com/";
    }
}