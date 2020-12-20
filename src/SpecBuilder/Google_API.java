package SpecBuilder;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class Google_API {

	@Test
	public void basic() {

		String add = "7000 Summer walk, OLD-PANVEL";

		// Request Spec Builder
		RequestSpecification request = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addQueryParam("key", "qaclick123").setContentType(ContentType.JSON).build();

		// Response Spec Builder
		ResponseSpecification response = new ResponseSpecBuilder().expectStatusCode(200).build();

		// Add Place
		String postResponse = given().spec(request).body(PayLoad.addPlace()).when().post("/maps/api/place/add/json")
				.then().spec(response).extract().response().asString();

		JsonPath js = new JsonPath(postResponse);
		String postPlace_id = js.get("place_id");
		System.out.println("Post Place_id : " + postPlace_id);

		// Get Place address
		String getResponse = given().spec(request).queryParam("place_id", postPlace_id).when()
				.get("/maps/api/place/get/json").then().spec(response).extract().response().asString();

		JsonPath js1 = new JsonPath(getResponse);
		String getAddress = js1.get("address");
		System.out.println("Get Added Address : " + getAddress);

		// Update Place address
		given().spec(request).body(PayLoad.updatePlace(postPlace_id, add)).when().put("/maps/api/place/update/json")
				.then().spec(response).extract().response().asString();

		// Get Updated Place address
		String getUpdatedResponse = given().spec(request).queryParam("place_id", postPlace_id).when()
				.get("/maps/api/place/get/json").then().spec(response).extract().response().asString();

		JsonPath js3 = new JsonPath(getUpdatedResponse);
		String getUpdatedAddress = js3.get("address");
		System.out.println("Get Updated Address : " + getUpdatedAddress);

		// Delete Added Place
		String deleteResponse = given().spec(request).body(PayLoad.deletePlace(postPlace_id)).when()
				.delete("/maps/api/place/delete/json").then().spec(response).extract().response().asString();

		JsonPath js4 = new JsonPath(deleteResponse);
		String getDeleteStatus = js4.get("status");
		System.out.println("Get Deleted Status: " + getDeleteStatus);

		// Get Updated Place address after delete operation
		String getDeletedResponse = given().spec(request).queryParam("place_id", postPlace_id).when()
				.get("/maps/api/place/get/json").then().assertThat().statusCode(404).extract().response().asString();

		JsonPath js5 = new JsonPath(getDeletedResponse);
		String getDeletedMsg = js5.get("msg");
		System.out.println("Get Deleted Msg : " + getDeletedMsg);
	}
}