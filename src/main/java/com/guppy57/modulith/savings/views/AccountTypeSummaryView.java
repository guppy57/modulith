package com.guppy57.modulith.savings.views;

import com.guppy57.modulith.savings.AccountTypeEnum;

public record AccountTypeSummaryView(
        AccountTypeEnum type,
        double total,
        double typePcntOfTotalSaved
) {
}
