alter table habits_habit drop constraint habits_habit_user_id_fkey;
alter table savings_accounts drop constraint savings_accounts_user_id_fkey;

delete from users;

alter table users drop column id;
alter table users add column id uuid primary key references auth.users (id) on delete cascade;

alter table habits_habit alter column user_id type uuid using null::uuid;
alter table habits_habit add constraint habits_habit_user_id_fkey foreign key (user_id) references users (id);

alter table savings_accounts alter column user_id type uuid using null::uuid;
alter table savings_accounts add constraint savings_accounts_user_id_fkey foreign key (user_id) references users (id);
