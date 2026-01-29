migrate:
    docker compose up flyway
create-migration-file:
    touch ./db/migrations/V$(date +%Y%m%d%H%M%S)__migration.sql