create table savings_accounts (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id bigint not null references users (id),
    name text not null unique,
    type text not null check (type in ('BROKERAGE', 'ROTH', 'RESERVE')),
    current_value float not null default 0.0,
    created_at timestamptz not null default now()
);

create table savings_entries (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    account_id bigint not null references savings_accounts (id),
    entry_date date not null default current_date,
    created_at timestamptz not null default now()
);

create index savings_accounts_user_id_idx on savings_accounts (user_id);
create index savings_entries_account_id_idx on savings_entries (account_id);

alter table users
add column savings_goal float,
add column savings_monthly_goal float;