import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class Book_API {

	@Test
	public void bookValidation() {

		// 1. Print No of courses returned by API
		JsonPath js = new JsonPath(PayLoad.courseDetails());
		int courseSize = js.getInt("courses.size()");
		System.out.println("1. No of courses returned by API : " + courseSize);

		// 2. Print Purchase Amount
		int purchaseAmt = js.getInt("dashboard.purchaseAmount");
		System.out.println("2. Purchase Amount : " + purchaseAmt);

		// 3. Print Title of the first course
		String title = js.getString("courses[0].title");
		System.out.println("3. Title of the first course : " + title);

		// 4. Print All course titles and their respective Prices
		System.out.println("4. All course titles and their respective Prices : ");
		for (int i = 0; i < courseSize; i++) {
			String allTitle = js.getString("courses[" + i + "].title");
			int allPrices = js.getInt("courses[" + i + "].price");
			System.out.println("   " + allTitle + " : " + allPrices);
		}

		// 5. Print no of copies sold by RPA Course
		for (int i = 0; i < courseSize; i++) {
			String allTitle = js.getString("courses[" + i + "].title");
			if (allTitle.equals("RPA")) {
				int copies = js.getInt("courses[" + i + "].copies");
				System.out.println("5. No of copies sold by RPA Course : " + copies);
				break;
			}
		}

		// 6. Verify if Sum of all Course prices matches with Purchase Amount
		int sum = 0;
		for (int i = 0; i < courseSize; i++) {
			int allPrices = js.getInt("courses[" + i + "].price");
			int allCopies = js.getInt("courses[" + i + "].copies");
			int total = allPrices * allCopies;
			sum = sum + total;
		}
		System.out.println("6. Sum of all Course prices : " + sum);
		Assert.assertEquals(sum, purchaseAmt);

	}
}
