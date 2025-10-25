package Demos.Demos;

import io.restassured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import org.hamcrest.*;
import org.hamcrest.MatcherAssert;

public class APIS {
	public static void main(String[] args) {

		Response res = given().log().all().baseUri("https://jsonplaceholder.typicode.com/").contentType(ContentType.JSON).when()
				.get("/users").then().log().all().assertThat().statusCode(200).extract().response();
	}
}
