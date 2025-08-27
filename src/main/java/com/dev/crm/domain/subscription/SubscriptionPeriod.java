package com.dev.crm.domain.subscription;

import java.time.LocalDate;

public enum SubscriptionPeriod {
    ONE_MONTH,
    THREE_MONTHS,
    SIX_MONTHS,
    ONE_YEAR,
    TWO_YEARS;

    public LocalDate calculateEndDate() {
        return calculateEndDate(LocalDate.now());
    }

    public LocalDate calculateEndDate(LocalDate startDate) {
        long months = switch (this) {
            case ONE_MONTH -> 1;
            case THREE_MONTHS -> 3;
            case SIX_MONTHS -> 6;
            case ONE_YEAR -> 12;
            case TWO_YEARS -> 24;
        };
        return startDate.plusMonths(months);
    }

}
