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
