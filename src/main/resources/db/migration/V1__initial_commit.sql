create table urls
(
    id         bigint auto_increment
        primary key,
    url        varchar(255)                not null,
    short_code varchar(255)                not null,
    created_at date default (current_date) not null,
    updated_at date default (current_date) not null
);

