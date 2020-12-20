package Serialization;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Google {

	public static void main(String[] args) {
		GoogleBody obj = new GoogleBody();
		Location location = new Location();
		location.setLat(-38.383494);
		location.setLng(33.427362);
		obj.setLocation(location);

		obj.setAccuracy(50);
		obj.setName("Frontline house");
		obj.setPhone_number("(+91) 983 893 3937");
		obj.setAddress("29, side layout, cohen 09");

		List<String> type = new ArrayList<>();
		type.add("shoe park");
		type.add("shop");
		obj.setTypes(type);

		obj.setWebsite("http://google.com");
		obj.setLanguage("French-IN");

		RestAssured.baseURI = "https://rahulshettyacademy.com";
		Response response = given().log().all().queryParam("key", "qaclick123").body(obj).when()
				.post("/maps/api/place/delete/json").then().assertThat().statusCode(200).extract().response();

		String responseString = response.asString();
		System.out.println(responseString);
	}
}