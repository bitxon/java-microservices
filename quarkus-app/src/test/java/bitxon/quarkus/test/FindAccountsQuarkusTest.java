package bitxon.quarkus.test;

import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.is;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class FindAccountsQuarkusTest extends AbstractQuarkusTest {

    @Test
    public void getAll() {
        //@formatter:off
        when()
            .get("/accounts")
        .then()
            .statusCode(200)
            .body("findAll { it.id == 8 }.size()", is(1)) // no duplicates because of join
            .body("find { it.id == 8 }.wallets.size()", is(2));
        //@formatter:on
    }
}
