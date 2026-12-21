package bitxon.dropwizard.mapper;

import bitxon.common.api.model.Account;
import bitxon.common.api.model.Wallet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface AccountMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "primaryCurrency", source = "primaryCurrency")
    @Mapping(target = "wallets", source = "wallets")
    Account mapToApi(bitxon.dropwizard.db.model.Account src);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "primaryCurrency", source = "primaryCurrency")
    @Mapping(target = "wallets", source = "wallets")
    bitxon.dropwizard.db.model.Account  mapToDb(Account src);

    @Mapping(target = "currency", source = "currency")
    @Mapping(target = "moneyAmount", source = "moneyAmount")
    Wallet mapToApi(bitxon.dropwizard.db.model.Wallet src);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "currency", source = "currency")
    @Mapping(target = "moneyAmount", source = "moneyAmount")
    bitxon.dropwizard.db.model.Wallet mapToDb(Wallet src);
}
