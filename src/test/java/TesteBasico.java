import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class TesteBasico {

    @Test
    public void testGetBooking() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        given()
                .header("Accept", "*/*")
       .when()
                .get("/booking/")
       .then()
                .statusCode(200)
                .log().all();

    }
}

