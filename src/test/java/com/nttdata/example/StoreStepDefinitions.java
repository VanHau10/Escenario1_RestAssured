package com.nttdata.example;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.util.Map;

public class StoreStepDefinitions {

    private Response response;
    private int orderId;
    private int petId;
    private int quantity;
    private String status;

    @Given("que envío una solicitud para crear una orden con:")
    public void crearOrden(io.cucumber.datatable.DataTable dataTable) {
        java.util.List<java.util.Map<String, String>> dataList = dataTable.asMaps(String.class, String.class);
        java.util.Map<String, String> data = dataList.get(0);

        orderId = Integer.parseInt(data.get("id"));
        petId = Integer.parseInt(data.get("petId"));
        quantity = Integer.parseInt(data.get("quantity"));
        status = data.get("status");

        RestAssured.baseURI = "https://petstore.swagger.io";

        response = given()
                .contentType(ContentType.JSON)
                .body("{\"id\": " + orderId + ", \"petId\": " + petId + ", \"quantity\": " + quantity + ", \"status\": \"" + status + "\"}")
                .when()
                .post("/v2/store/order");
    }


    @When("consulto la orden con el ID {int}")
    public void consultarOrden(int id) {
        response = given()
                .pathParam("orderId", id)
                .when()
                .get("/v2/store/order/{orderId}");
    }

    @Then("la respuesta debe tener status {int} y los datos deben coincidir")
    public void validarRespuesta(int statusCode) {
        response.then()
                .statusCode(statusCode)
                .body("id", equalTo(orderId))
                .body("petId", equalTo(petId))
                .body("quantity", equalTo(quantity))
                .body("status", equalTo(status));
    }
}
