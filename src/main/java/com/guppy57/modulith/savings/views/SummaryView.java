package com.guppy57.modulith.savings.views;

import java.util.List;

public record SummaryView(
        double totalSaved,
        double totalSavedPcnt,
        double totalSavedThisMonth,
        double totalSavedThisYear,
        double totalLeftToSave,
        List<AccountSummaryView> accountSummaries,
        double averageSavedPerMonth,
        int projectedEndMonthPerMonthlyGoal,
        int projectedEndMonthPerAverageSaved
) {
}
