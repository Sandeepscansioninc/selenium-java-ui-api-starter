
package com.example.api.tests;

import com.example.api.specs.Specs;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;
import org.testng.annotations.Test;

public class ReqResApiTest {

    @Test
    public void shouldListUsers() {
        Response res = RestAssured
                .given()
                .spec(Specs.reqres())
                .queryParam("page", 2)
                .when()
                .get("/users")
                .then()
                .statusCode(200)
                .extract()
                .response();

        int perPage = res.jsonPath().getInt("per_page");
        Assertions.assertThat(perPage).isGreaterThan(0);
    }

    @Test
    public void shouldCreateUser() {
        String body = "{ \"name\": \"morpheus\", \"job\": \"leader\" }";

        Response res = RestAssured
                .given()
                .spec(Specs.reqres())
                .body(body)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .extract()
                .response();

        Assertions.assertThat(res.jsonPath().getString("id")).isNotBlank();
    }
}
