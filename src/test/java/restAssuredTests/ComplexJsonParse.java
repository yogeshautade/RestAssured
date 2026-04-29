package restAssuredTests;

import Utilities.Payloads;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {
	
	public static void main(String[] args) {
		
		JsonPath js=new JsonPath(Payloads.CoursePrice());
		// Print no courses 
		int n=js.getInt("courses.size()");
		System.out.println(n);
		
		// print purchase amount
		 int amount=js.getInt("dashboard.purchaseAmount");
		System.out.println("Purcgase amount:"+amount);
		
		//print title of frist course
		String title=js.getString("courses.title[0]");
		System.out.println(title);
		
		//4. Print All course titles and their respective Prices
		
	}

}
