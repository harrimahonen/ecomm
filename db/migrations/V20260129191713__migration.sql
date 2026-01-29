create table product (
                         id             bigint generated always as identity primary key,
                         name           text   not null,
                         description    text   not null,
                         price          decimal(10, 2) not null,
                         stock_quantity integer        not null default 0,
                         category       text,
                         image_url      text,
                         url_slug       text unique not null,
                         sku            text unique not null,

                         created_at     timestamptz      not null default current_timestamp,
                         updated_at     timestamptz      not null default current_timestamp
);