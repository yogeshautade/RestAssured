package restAssuredTests;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

import Utilities.Payloads;
import Utilities.ReusableMethods;
public class Basics {
	public static void main(String[] args) {
		RestAssured.baseURI = "https://rahulshettyacademy.com";
		String response=given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json")
		.body(Payloads.Addplace())
		.when().post("/maps/api/place/add/json").
		then().log().all().statusCode(200).body("scope",equalTo("APP")).
		header("Server","Apache/2.4.52 (Ubuntu)").extract().asString();
		// create separate class for return json data
		JsonPath js=ReusableMethods.rawJson(response);
		String Place_id=js.getString("place_id");
		System.out.println(Place_id);
		
		// Update a place
		String address="70 Summer walk, USA";
		given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json")
				.body("{\r\n"
						+ "\"place_id\":\""+Place_id+"\",\r\n"
						+ "\"address\":\""+address+"\",\r\n"
						+ "\"key\":\"qaclick123\"\r\n"
						+ "}\r\n"
						+ "")
				.when().put("/maps/api/place/update/json").
				then().log().all().statusCode(200).body("msg",equalTo("Address successfully updated"));
		
		
		// Get updated place
				Response response1=given().queryParam("key","qaclick123").queryParam("place_id",Place_id )
		.when().get("/maps/api/place/get/json").then().log().all().assertThat().statusCode(200).extract().response();
				
				String ActualAddress=response1.jsonPath().getString("address");
				System.out.println(ActualAddress);
				
				Assert.assertEquals(ActualAddress, address);
	}

}
