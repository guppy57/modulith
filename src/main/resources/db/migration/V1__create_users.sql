CREATE TABLE users (
    id             bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    email          text        NOT NULL UNIQUE,
    created_at     timestamptz NOT NULL DEFAULT now(),
    sort_direction text        NOT NULL DEFAULT 'ASC' CHECK (sort_direction IN ('ASC', 'DESC')),
    -- ISO day of week: 1 = Monday ... 7 = Sunday
    week_start_day smallint    NOT NULL DEFAULT 1 CHECK (week_start_day BETWEEN 1 AND 7)
);

-- Authentication is deferred: the app serves a single default user for now.
INSERT INTO users (email) VALUES ('default@local');
