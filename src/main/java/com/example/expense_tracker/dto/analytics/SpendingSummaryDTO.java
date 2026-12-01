package com.example.expense_tracker.dto.analytics;

import java.math.BigDecimal;

public record SpendingSummaryDTO(
        BigDecimal totalSpent,
        BigDecimal dailyAverage,
        long transactionCount,
        BigDecimal previousPeriodSpent,
        BigDecimal percentageChange
) {
}
