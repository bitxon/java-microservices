package bitxon.common.api.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;

@Builder
public record Wallet(
    @NotNull
    @Pattern(regexp = "USD|EUR|GBP")
    String currency,
    @NotNull
    @PositiveOrZero
    Integer moneyAmount
) {
}
