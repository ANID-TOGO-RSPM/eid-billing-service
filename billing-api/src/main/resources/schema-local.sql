create table if not exists apim_metrics (
    application_id bigserial primary key,
    application_name varchar(255) not null
);
