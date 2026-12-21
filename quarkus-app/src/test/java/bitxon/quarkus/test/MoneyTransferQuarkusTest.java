package bitxon.quarkus.test;

import static bitxon.common.api.constant.Constants.DIRTY_TRICK_HEADER;
import static bitxon.common.api.constant.Constants.DirtyTrick.FAIL_TRANSFER;
import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;

import bitxon.common.api.model.MoneyTransfer;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@QuarkusTest
public class MoneyTransferQuarkusTest extends AbstractQuarkusTest {


    @ParameterizedTest
    @CsvSource({
        "USD -> USD,               1, 2, USD, 40, 300, USD, 613",
        "GBP -> USD (primary),     6, 5, GBP, 25, 55,  USD, 150",
        "GBP -> GBP (not primary), 7, 8, GBP, 25, 35,  GBP, 65"
    })
    public void transfer(String description, long senderId, long recipientId,
                  String transferCurrency, int transferAmount, int expectedSenderMoney,
                  String recipientCurrency, int expectedRecipientMoney) {

        var requestBody = MoneyTransfer.builder()
            .senderId(senderId)
            .recipientId(recipientId)
            .currency(transferCurrency)
            .moneyAmount(transferAmount)
            .build();

        //@formatter:off
        given()
            .body(requestBody)
            .contentType(ContentType.JSON)
        .when()
            .post("/accounts/transfers")
        .then()
            .statusCode(204);


        assertMoneyAmount(senderId, transferCurrency, expectedSenderMoney);
        assertMoneyAmount(recipientId, recipientCurrency, expectedRecipientMoney);
        //@formatter:on
    }

    @Test
    public void transferWithServerProblemDuringTransfer() {
        var transferAmount = 40;
        // Sender
        var senderId = 3L;
        var senderMoneyAmountOriginal = 79;
        // Recipient
        var recipientId = 4L;
        var recipientMoneyAmountOriginal = 33;

        var requestBody = MoneyTransfer.builder()
            .senderId(senderId)
            .recipientId(recipientId)
            .currency("USD")
            .moneyAmount(transferAmount)
            .build();

        //@formatter:off
        given()
            .body(requestBody)
            .header(DIRTY_TRICK_HEADER, FAIL_TRANSFER)
            .contentType(ContentType.JSON)
        .when()
            .post("/accounts/transfers")
        .then()
            .statusCode(500)
            .body("errors", hasItem("Dirty Trick: Error during money transfer"));
        //@formatter:on

        assertMoneyAmount(senderId, "USD", senderMoneyAmountOriginal);
        assertMoneyAmount(recipientId, "USD", recipientMoneyAmountOriginal);
    }

    @ParameterizedTest
    @CsvSource({
        "3, 4, EUR, Sender wallet not found",
        "3, 9, USD, Recipient wallet not found"
    })
    public void transferWithoutWallet(long senderId, long recipientId, String currency, String expectedError) {
        var requestBody = MoneyTransfer.builder()
            .senderId(senderId)
            .recipientId(recipientId)
            .currency(currency)
            .moneyAmount(10)
            .build();

        //@formatter:off
        given()
            .body(requestBody)
            .contentType(ContentType.JSON)
        .when()
            .post("/accounts/transfers")
        .then()
            .statusCode(404)
            .body("errors", hasItem(expectedError));
        //@formatter:on
    }

    @Test
    public void transferWithoutExchangeRate() {
        var requestBody = MoneyTransfer.builder()
            .senderId(3L)
            .recipientId(10L) // The only wallet is CHF
            .currency("USD")
            .moneyAmount(10)
            .build();

        //@formatter:off
        given()
            .body(requestBody)
            .contentType(ContentType.JSON)
        .when()
            .post("/accounts/transfers")
        .then()
            .statusCode(500);
        //@formatter:on

        assertMoneyAmount(3, "USD", 79);
        assertMoneyAmount(10, "CHF", 70);
    }

    @Test
    public void transferWithoutRequiredField() {

        var requestBody = MoneyTransfer.builder()
            .senderId(1L)
            .recipientId(2L)
            .currency("USD")
            .moneyAmount(null) // Required field is null
            .build();

        //@formatter:off
        given()
            .body(requestBody)
            .contentType(ContentType.JSON)
        .when()
            .post("/accounts/transfers")
        .then()
            .statusCode(422)
            .body("errors", hasItem("'moneyAmount' must not be null"));
        //@formatter:on
    }

    private static void assertMoneyAmount(long accountId, String currency, int expectedMoneyAmount) {
        get("/accounts/" + accountId).then()
            .body("wallets.find { it.currency == '" + currency + "' }.moneyAmount", is(expectedMoneyAmount));
    }
}
