Feature: Add the product in the products

Scenario: Verify that the product is added successfully
Given I will hit the url for adding products
When  I will pass the data of the product
Then IT should return code for created
