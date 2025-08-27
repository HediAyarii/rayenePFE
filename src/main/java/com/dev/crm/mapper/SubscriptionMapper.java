package com.dev.crm.mapper;

import com.dev.crm.domain.provider.Product;
import com.dev.crm.domain.provider.Provider;
import com.dev.crm.domain.subscription.Billing;
import com.dev.crm.domain.subscription.Subscription;
import com.dev.crm.domain.user.User;
import com.dev.crm.model.request.subscription.BillingDTO;
import com.dev.crm.model.request.subscription.CreateSubscriptionRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface SubscriptionMapper {

    SubscriptionMapper INSTANCE = Mappers.getMapper(SubscriptionMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "billing", ignore = true)
    @Mapping(target = "status", constant = "ACTIVE")
    @Mapping(target = "startDate", source = "request", qualifiedByName = "setSubscriptionStartDate")
    @Mapping(target = "endDate", source = "request", qualifiedByName = "setSubscriptionEndDate")
    @Mapping(target = "user", source = "user")
    @Mapping(target = "provider", source = "provider")
    @Mapping(target = "products", source = "products")
    Subscription subscriptionCreateRequestToSubscription(CreateSubscriptionRequest request, User user, Provider provider, List<Product> products);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "subscription", ignore = true)
    @Mapping(target = "paymentStatus", constant = "COMPLETED")
    @Mapping(target = "paymentDate", source = "billingDTO", qualifiedByName = "setBillingPaymentDate")
    Billing billingDtoToBilling(BillingDTO billingDTO);

    @Named("setSubscriptionStartDate")
    default LocalDate setSubscriptionStartDate(Object ignore) {
        return LocalDate.now();
    }

    @Named("setSubscriptionEndDate")
    default LocalDate setSubscriptionEndDate(CreateSubscriptionRequest request) {
        return request.getPeriod().calculateEndDate();
    }

    @Named("setBillingPaymentDate")
    default LocalDate setBillingPaymentDate(Object ignore) {
        return LocalDate.now();
    }

}
