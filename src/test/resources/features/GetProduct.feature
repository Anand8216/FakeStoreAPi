Feature: Get All Products

Scenario: Verify the get api for the products
  Given I hit the url of get product api endpoints
  When I pass url of products in the request
  Then I receive the status code success

