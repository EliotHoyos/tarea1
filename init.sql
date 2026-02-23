
create table if not exists productos(
    id BIGINT AUTO_INCREMENTE PRIMARY KEY,
    nombre varchar(200) not null,
    precio decimal(10,2) not null DEFAULT 0.00
);
insert into products(nombre, precio) values ("Samsung A17", "599.99");
insert into products(nombre, precio) values ("Audifono Gamer", "55.99");