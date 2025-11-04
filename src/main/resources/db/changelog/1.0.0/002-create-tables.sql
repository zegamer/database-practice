create table planes.stuff (
    id uuid primary key default gen_random_uuid(),
    name varchar(255) not null,
    type varchar(100) not null,
    company varchar(255) not null
);