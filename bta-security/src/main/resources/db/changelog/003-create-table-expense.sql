create table expenses
(
    id             bigint auto_increment primary key,
    expense_id     varchar(255)   not null unique,
    expense_name   varchar(255)   not null,
    description    TEXT,
    expense_amount decimal(20, 2) not null,
    category_id    bigint         not null,
    date           DATE           not null,
    created_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    user_id        bigint         not null,

    constraint fk_expense_category
        foreign key (category_id) references categories (id)
            on delete restrict,

    constraint fk_expense_user
        foreign key (user_id) references users (id)
            on delete cascade
);

create index idx_expense_category_id
    on expenses (category_id);

create index idx_expense_user_id
    on expenses (user_id);

-- Sample data insertion
-- insert into expenses (expense_id, expense_name, description, expense_amount, category_id, date, user_id)
-- values ('EXP001', 'Office Supplies', 'Purchase of office stationery', 150.75, 1, '2024-01-15', 1),
--        ('EXP002', 'Travel Expenses', 'Business trip to New York', 1200.00, 2, '2024-02-10', 2),
--        ('EXP003', 'Client Entertainment', 'Dinner with clients', 300.50, 3, '2024-03-05', 1);