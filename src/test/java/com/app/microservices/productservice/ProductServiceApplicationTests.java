package com.app.microservices.productservice;

import io.restassured.RestAssured;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.MongoDBContainer;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProductServiceApplicationTests {

	@ServiceConnection
	static MongoDBContainer mongoDbContainer = new MongoDBContainer("mongo:7.0.5");
	@LocalServerPort
	private Integer port;

	@BeforeEach
	void setup(){
		RestAssured.baseURI = "http://localhost";
		RestAssured.port = port;
	}

	{
		mongoDbContainer.start();
	}

	@Test
	void shouldCreateProducts() {
		String requestBody = """
				{
				    "name" : "iphone 15",
				    "description" : "iPhone 15 is a smartphone from Apple" ,
				    "price" : 1000
				}
				""";
	RestAssured.given()
			.contentType("application/json")
			.body(requestBody)
			.when()
			.post("api/product")
			.then()
			.statusCode(201)
			.body("id", Matchers.notNullValue())
			.body("name",Matchers.equalTo("iphone 15"));

	}



}
