
public class PayLoad {

	public static String addPlace() {
		return "{\r\n" + "  \"location\": {\r\n" + "    \"lat\": -38.383494,\r\n" + "    \"lng\": 33.427362\r\n"
				+ "  },\r\n" + "  \"accuracy\": 50,\r\n" + "  \"name\": \"BABA-AAI house\",\r\n"
				+ "  \"phone_number\": \"(+91) 983 893 3937\",\r\n"
				+ "  \"address\": \"29, side layout, cohen 09\",\r\n" + "  \"types\": [\r\n" + "    \"shoe park\",\r\n"
				+ "    \"shop\"\r\n" + "  ],\r\n" + "  \"website\": \"http://google.com\",\r\n"
				+ "  \"language\": \"French-IN\"\r\n" + "}";
	}

	public static String updatePlace(String place_id, String add) {
		return "{\r\n" + "\"place_id\":\"" + place_id + "\",\r\n" + "\"address\":\"" + add + "\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n" + "}";
	}

	public static String deletePlace(String place_id) {
		return "{\r\n" + "    \"place_id\":\"" + place_id + "\"\r\n" + "}";
	}

	public static String courseDetails() {
		return "{\r\n" + "  \"dashboard\": {\r\n" + "    \"purchaseAmount\": 920,\r\n"
				+ "    \"website\": \"rahulshettyacademy.com\"\r\n" + "  },\r\n" + "  \"courses\": [\r\n" + "    {\r\n"
				+ "      \"title\": \"Selenium Python\",\r\n" + "      \"price\": 50,\r\n" + "      \"copies\": 6\r\n"
				+ "    },\r\n" + "    {\r\n" + "      \"title\": \"Cypress\",\r\n" + "      \"price\": 40,\r\n"
				+ "      \"copies\": 4\r\n" + "    },\r\n" + "    {\r\n" + "      \"title\": \"RPA\",\r\n"
				+ "      \"price\": 45,\r\n" + "      \"copies\": 10\r\n" + "    },\r\n" + "    {\r\n"
				+ "      \"title\": \"Python\",\r\n" + "      \"price\": 10,\r\n" + "      \"copies\": 1\r\n"
				+ "    }\r\n" + "  ]\r\n" + "}";
	}

	public static String addBook(String isbn, String aisle) {
		return "{\r\n" + "\r\n" + "\"name\":\"Learn Selenium Web Automation with Java\",\r\n" + "\"isbn\":\"" + isbn
				+ "\",\r\n" + "\"aisle\":\"" + aisle + "\",\r\n" + "\"author\":\"Rahul Shetty\"\r\n" + "}";
	}

	public static String deleteBook(String id) {
		return "{\r\n" + " \r\n" + "\"ID\" : \"" + id + "\"\r\n" + " \r\n" + "} ";
	}
}