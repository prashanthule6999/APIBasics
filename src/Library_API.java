import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Library_API {

	@Test(dataProvider = "bookData")
	public void library(String isbn, String aisle) {
		// Add Book
		RestAssured.baseURI = "http://216.10.245.166";
		String postResponse = given().header("Content-Type", "application/json").body(PayLoad.addBook(isbn, aisle))
				.when().post("Library/Addbook.php").then().assertThat().statusCode(200).extract().response().asString();

		JsonPath js = new JsonPath(postResponse);
		String bookId = js.get("ID");
		System.out.println("Added Book ID : " + bookId);
	}

	@DataProvider(name = "bookData")
	public Object[][] getData() {
		return new Object[][] { { "mmqn", "0231" }, { "lqklk", "787" }, { "ujqhg", "659" } };
	}
}
