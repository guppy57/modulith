package com.guppy57.modulith.savings.views;

import com.guppy57.modulith.savings.AccountTypeEnum;

public record AccountSummaryView(
        long accountId,
        String accountName,
        AccountTypeEnum type,
        double total,
        double accountPcntOfTotalSaved
) {
}
