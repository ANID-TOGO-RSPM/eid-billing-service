create table if not exists apim_metrics (
    application_id bigserial primary key,
    application_name varchar(255) not null
);

create table if not exists api_pricing (
    id bigserial primary key,
    endpoint_name varchar(255),
    unit_price double precision,
    description varchar(255)
);

create table if not exists invoices (
    id bigserial primary key,
    invoice_number varchar(255),
    partner_id bigint,
    period_start date,
    period_end date,
    amount_ht double precision,
    tax_rate double precision,
    amount_ttc double precision,
    status varchar(50),
    created_at timestamp,
    modified_at timestamp
);

create table if not exists transactions (
    id bigserial primary key,
    partner_id bigint not null,
    ip_address varchar(255),
    api_endpoint varchar(255),
    timestamp timestamp,
    amount double precision,
    status varchar(50)
);

create table if not exists payments (
    id bigserial primary key,
    invoice_id bigint,
    payment_date date,
    amount double precision,
    payment_method varchar(50),
    receipt_number varchar(255)
);

create table if not exists invoice_history (
    id bigserial primary key,
    invoice_id bigint,
    modified_by varchar(255),
    modified_at timestamp,
    changes_description varchar(255)
);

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

create table if not exists infos_partners (
    id bigserial primary key,
    nif varchar(255),
    domaine_activite varchar(255),
    email_entite varchar(255),
    adresse_entite varchar(255),
    application_id bigint not null unique,
    constraint fk_infos_partners_application
        foreign key (application_id) references apim_metrics(application_id)
);

alter table if exists invoices
    add constraint fk_invoices_partner
    foreign key (partner_id) references apim_metrics(application_id);

alter table if exists transactions
    add constraint fk_transactions_partner
    foreign key (partner_id) references apim_metrics(application_id);

alter table if exists payments
    add constraint fk_payments_invoice
    foreign key (invoice_id) references invoices(id);

alter table if exists invoice_history
    add constraint fk_invoice_history_invoice
    foreign key (invoice_id) references invoices(id);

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

create unique index if not exists ux_infos_partners_nif
    on infos_partners (nif)
    where nif is not null;

create unique index if not exists ux_infos_partners_email_entite
    on infos_partners (email_entite)
    where email_entite is not null;
