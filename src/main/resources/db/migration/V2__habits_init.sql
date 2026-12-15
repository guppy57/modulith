CREATE TABLE habits_habit (
    id            bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id       bigint  NOT NULL REFERENCES users (id),
    name          text    NOT NULL,
    frequency     text    NOT NULL CHECK (frequency IN ('DAILY', 'WEEKLY')),
    value_type    text    NOT NULL CHECK (value_type IN ('STATUS', 'NUMBER', 'TEXT')),
    display_order integer NOT NULL,
    created_date  date    NOT NULL DEFAULT current_date,
    retired_date  date,
    CONSTRAINT habits_habit_retired_after_created CHECK (retired_date IS NULL OR retired_date >= created_date),
    -- target for the composite foreign keys of the entry tables
    CONSTRAINT habits_habit_id_frequency_value_type_key UNIQUE (id, frequency, value_type)
);

CREATE INDEX habits_habit_user_id_idx ON habits_habit (user_id);

-- Daily entries: only for DAILY habits, one per habit per day.
CREATE TABLE habits_daily_entry (
    id            bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    habit_id      bigint   NOT NULL,
    frequency     text     NOT NULL DEFAULT 'DAILY' CHECK (frequency = 'DAILY'),
    value_type    text     NOT NULL,
    entry_date    date     NOT NULL,
    status        smallint,
    numeric_value numeric,
    text_value    text,
    CONSTRAINT habits_daily_entry_habit_fk
        FOREIGN KEY (habit_id, frequency, value_type)
        REFERENCES habits_habit (id, frequency, value_type) ON DELETE CASCADE,
    CONSTRAINT habits_daily_entry_habit_date_key UNIQUE (habit_id, entry_date),
    -- only the value column matching the habit's value type may be filled
    CONSTRAINT habits_daily_entry_value_matches_type CHECK (
        (value_type = 'STATUS' AND numeric_value IS NULL AND text_value IS NULL) OR
        (value_type = 'NUMBER' AND status IS NULL AND text_value IS NULL) OR
        (value_type = 'TEXT'   AND status IS NULL AND numeric_value IS NULL)
    )
);

-- Weekly entries: only for WEEKLY habits, one per habit per week.
-- (That week_start_date falls on the user's week_start_day is enforced in the service layer.)
CREATE TABLE habits_weekly_entry (
    id              bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    habit_id        bigint   NOT NULL,
    frequency       text     NOT NULL DEFAULT 'WEEKLY' CHECK (frequency = 'WEEKLY'),
    value_type      text     NOT NULL,
    week_start_date date     NOT NULL,
    status          smallint,
    numeric_value   numeric,
    text_value      text,
    CONSTRAINT habits_weekly_entry_habit_fk
        FOREIGN KEY (habit_id, frequency, value_type)
        REFERENCES habits_habit (id, frequency, value_type) ON DELETE CASCADE,
    CONSTRAINT habits_weekly_entry_habit_week_key UNIQUE (habit_id, week_start_date),
    CONSTRAINT habits_weekly_entry_value_matches_type CHECK (
        (value_type = 'STATUS' AND numeric_value IS NULL AND text_value IS NULL) OR
        (value_type = 'NUMBER' AND status IS NULL AND text_value IS NULL) OR
        (value_type = 'TEXT'   AND status IS NULL AND numeric_value IS NULL)
    )
);
