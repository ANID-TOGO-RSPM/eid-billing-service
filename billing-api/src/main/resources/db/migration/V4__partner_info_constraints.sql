create unique index if not exists ux_infos_partners_nif
    on infos_partners (nif)
    where nif is not null;

create unique index if not exists ux_infos_partners_email_entite
    on infos_partners (email_entite)
    where email_entite is not null;
