create table if not exists users (
    id bigserial primary key,
    username varchar(255) not null unique,
    password varchar(255) not null,
    enabled boolean not null,
    created_at timestamp,
    updated_at timestamp
);

create table if not exists roles (
    id bigserial primary key,
    name varchar(100) not null unique
);

create table if not exists permissions (
    id bigserial primary key,
    name varchar(150) not null unique
);

create table if not exists user_roles (
    user_id bigint not null,
    role_id bigint not null,
    primary key (user_id, role_id),
    constraint fk_user_roles_user foreign key (user_id) references users(id),
    constraint fk_user_roles_role foreign key (role_id) references roles(id)
);

create table if not exists role_permissions (
    role_id bigint not null,
    permission_id bigint not null,
    primary key (role_id, permission_id),
    constraint fk_role_permissions_role foreign key (role_id) references roles(id),
    constraint fk_role_permissions_permission foreign key (permission_id) references permissions(id)
);

alter table if exists api_pricing
    add column if not exists created_by varchar(255),
    add column if not exists created_at timestamp,
    add column if not exists updated_by varchar(255),
    add column if not exists updated_at timestamp;

alter table if exists invoices
    add column if not exists created_by varchar(255),
    add column if not exists updated_by varchar(255);

alter table if exists payments
    add column if not exists created_by varchar(255),
    add column if not exists created_at timestamp,
    add column if not exists updated_by varchar(255),
    add column if not exists updated_at timestamp;

alter table if exists transactions
    add column if not exists created_by varchar(255),
    add column if not exists created_at timestamp,
    add column if not exists updated_by varchar(255),
    add column if not exists updated_at timestamp;

alter table if exists invoice_history
    add column if not exists created_by varchar(255),
    add column if not exists created_at timestamp;
