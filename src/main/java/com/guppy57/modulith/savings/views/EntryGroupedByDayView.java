package com.guppy57.modulith.savings.views;

import java.time.LocalDate;
import java.util.List;

public record EntryGroupedByDayView(
        LocalDate entryDate,
        double dailyTotal,
        List<EntryView> entries
) {
}
