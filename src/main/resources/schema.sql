-- Se ejecuta antes de que Hibernate cree las tablas.
-- Secuencia para el número de pedido (PED-000001, PED-000002, ...)
CREATE SEQUENCE IF NOT EXISTS seq_numero_pedido START 1;
