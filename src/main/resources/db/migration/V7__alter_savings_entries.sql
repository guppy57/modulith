alter table savings_entries
add constraint fk_savings_entries_savings_account
foreign key (account_id)
references savings_accounts (id)
on delete cascade;