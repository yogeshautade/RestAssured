package restAssuredTests;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import Utilities.Payloads;
import io.restassured.*;
import io.restassured.response.Response;

public class DynamicJson {
	
	@Test
	public void addBook() {
		RestAssured.baseURI="http://216.10.245.166";
		Response response=given().body(Payloads.addBook("ghh","862")).when().post("Library/Addbook.php").
				then().log().all().extract().response();
		String id=response.jsonPath().getString("ID");
		System.out.println("ID:"+id);
	}

}
