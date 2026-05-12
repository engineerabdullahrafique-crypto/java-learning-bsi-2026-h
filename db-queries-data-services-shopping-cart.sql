show
databases;

create database `data-services-shopping-cart`;
use `data-services-shopping-cart`;
CREATE TABLE shopping_cart
(
    cart_id VARCHAR(36) NOT NULL,
    grand_total DOUBLE NOT NULL,
    total_discount DOUBLE NOT NULL,
    PRIMARY KEY (cart_id)
);

CREATE TABLE item
(
    item_id VARCHAR(36) NOT NULL,
    upc BIGINT NOT NULL,
    color VARCHAR(255) NOT NULL,
    price DOUBLE NOT NULL,
    discount DOUBLE NOT NULL,
    PRIMARY KEY (item_id),
    UNIQUE (upc)
);

CREATE TABLE cart_item
(
    id BIGINT NOT NULL AUTO_INCREMENT,
    cart_id  VARCHAR(36) NOT NULL,
    item_id  VARCHAR(36) NOT NULL,
    quantity INT NOT NULL,
    PRIMARY KEY (id),
    UNIQUE (cart_id, item_id),
    CONSTRAINT fk_cart_item_cart
        FOREIGN KEY (cart_id)
            REFERENCES shopping_cart (cart_id)
            ON DELETE CASCADE,
    CONSTRAINT fk_cart_item_item
        FOREIGN KEY (item_id)
            REFERENCES item (item_id)
            ON DELETE CASCADE
);

INSERT INTO item (item_id, upc, color, price, discount)
VALUES ('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11', 100001, 'Red', 19.99, 0.0),
       ('b0eebc99-9c0b-4ef8-bb6d-6bb9bd380a22', 100002, 'Blue', 25.50, 2.0),
       ('c0eebc99-9c0b-4ef8-bb6d-6bb9bd380a33', 100003, 'Green', 15.00, 1.5),
       ('d0eebc99-9c0b-4ef8-bb6d-6bb9bd380a44', 100004, 'Black', 50.00, 5.0),
       ('e0eebc99-9c0b-4ef8-bb6d-6bb9bd380a55', 100005, 'White', 30.00, 3.0);