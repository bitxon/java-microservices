package bitxon.quarkus.test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

import java.time.LocalDate;
import java.util.List;

import bitxon.common.api.model.Account;
import bitxon.common.api.model.Wallet;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class CreateAccountQuarkusTest extends AbstractQuarkusTest {

    @Test
    public void create() {
        var account = Account.builder()
            .email("some-email@example.com")
            .firstName("MyName")
            .lastName("FamilyName")
            .dateOfBirth(LocalDate.of(1990, 1, 1))
            .primaryCurrency("USD")
            .wallets(List.of(new Wallet("USD", 893), new Wallet("GBP", 50)))
            .build();

        //@formatter:off
        given()
            .body(account)
            .contentType(ContentType.JSON)
        .when()
            .post("/accounts")
        .then()
            .statusCode(200)
            .body("id", notNullValue())
            .body("primaryCurrency", is("USD"))
            .body("wallets.find { it.currency == 'USD' }.moneyAmount", is(893))
            .body("wallets.find { it.currency == 'GBP' }.moneyAmount", is(50));
        //@formatter:on
    }

    @Test
    public void createWithMissedPrimaryCurrency() {
        var account = Account.builder()
            .email("some-email@example.com")
            .firstName("MyName")
            .lastName("FamilyName")
            .dateOfBirth(LocalDate.of(1990, 1, 1))
            .primaryCurrency(null) // Required field is null
            .wallets(List.of(new Wallet("USD", 893), new Wallet("GBP", 50)))
            .build();

        //@formatter:off
        given()
            .body(account)
            .contentType(ContentType.JSON)
        .when()
            .post("/accounts")
        .then()
            .statusCode(422)
            .body("errors", hasItem("'primaryCurrency' must not be null"));
        //@formatter:on
    }

    @Test
    public void createWithInvalidWallet() {
        var account = Account.builder()
            .email("some-email@example.com")
            .firstName("MyName")
            .lastName("FamilyName")
            .dateOfBirth(LocalDate.of(1990, 1, 1))
            .primaryCurrency("USD")
            .wallets(List.of(new Wallet("USD", null))) // Required field is null
            .build();

        //@formatter:off
        given()
            .body(account)
            .contentType(ContentType.JSON)
        .when()
            .post("/accounts")
        .then()
            .statusCode(422)
            .body("errors", hasItem("'wallets[0].moneyAmount' must not be null"));
        //@formatter:on
    }

    @Test
    public void createWithMissedEmail() {
        var account = Account.builder()
            .email(null) // Required field is null
            .firstName("MyName")
            .lastName("FamilyName")
            .dateOfBirth(LocalDate.of(1990, 1, 1))
            .primaryCurrency("USD")
            .wallets(List.of(new Wallet("USD", 893), new Wallet("GBP", 50)))
            .build();

        //@formatter:off
        given()
            .body(account)
            .contentType(ContentType.JSON)
        .when()
            .post("/accounts")
        .then()
            .statusCode(422)
            .body("errors", hasItem("'email' must not be empty"));
        //@formatter:on
    }
}
