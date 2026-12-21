package bitxon.common.api.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record Account(
    Long id,
    @NotEmpty
    @Email
    String email,
    @NotBlank
    String firstName,
    @NotBlank
    String lastName,
    @NotNull
    @Past
    LocalDate dateOfBirth,
    @NotNull
    @Pattern(regexp = "USD|EUR|GBP")
    String primaryCurrency,
    @NotEmpty
    List<@NotNull @Valid Wallet> wallets

) {
}
