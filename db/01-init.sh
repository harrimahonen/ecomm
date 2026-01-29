#!/usr/bin/env bash
set -e

psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<-EOSQL
create user ecomm with password 'ecomm';
create database ecomm with owner ecomm;

\c ecomm;

grant all privileges on schema public to ecomm;
EOSQL