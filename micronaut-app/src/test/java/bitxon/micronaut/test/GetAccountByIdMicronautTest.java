package bitxon.micronaut.test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import org.junit.jupiter.api.Test;

class GetAccountByIdMicronautTest extends AbstractMicronautTest {

    @Test
    void getById() {
        var expectedId = 9;

        //@formatter:off
        given()
            .pathParam("id", expectedId)
        .when()
            .get("/accounts/{id}")
        .then()
            .statusCode(200)
            .body("id", is(expectedId))
            .body("dateOfBirth", is("1999-09-29"))
            .body("primaryCurrency", is("USD"))
            .body("wallets.size()", is(1))
            .body("wallets[0].currency", is("EUR"))
            .body("wallets[0].moneyAmount", is(50));
        //@formatter:on
    }

    @Test
    void getByIdNotFound() {
        //@formatter:off
        given()
            .pathParam("id", Long.MAX_VALUE)
        .when()
            .get("/accounts/{id}")
        .then()
            .statusCode(404)
            .body("errors", hasItem("Resource not found"));
        //@formatter:on
    }
}
