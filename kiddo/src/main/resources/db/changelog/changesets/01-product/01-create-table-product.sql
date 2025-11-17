-- liquibase formatted sql
-- changeset deepak.khanal:customers-create-c1
-- preconditions onFail:CONTINUE onError:HALT
CREATE TABLE IF NOT EXISTS `customers`
(
    id          INT          AUTO_INCREMENT NOT NULL,
    full_name   VARCHAR(255)    NOT NULL,
     email       VARCHAR(255)   NOT NULL,
    password     VARCHAR(255)   NOT NULL,
    phone_number VARCHAR(255)    NULL,
    CONSTRAINT pk_customers  PRIMARY KEY(id)
);
-- changeset deepak.khanal:posts-alter-v1 context:dev
-- preconditions onFail:CONTINUE onError: HALT
ALTER TABLE `customers`
    ADD created_at TIMESTAMP NOT NULL,
    ADD updated_at TIMESTAMP NOT NULL
