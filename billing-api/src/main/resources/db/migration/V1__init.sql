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
