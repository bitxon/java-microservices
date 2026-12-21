package bitxon.common.api.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;

@Builder
public record MoneyTransfer(
    @Min(1)
    @NotNull
    Long senderId,
    @Min(1)
    @NotNull
    Long recipientId,
    @NotNull
    @Pattern(regexp = "USD|EUR|GBP")
    String currency,
    @PositiveOrZero
    @NotNull
    Integer moneyAmount
) {
}
