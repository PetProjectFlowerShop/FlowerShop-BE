CREATE TABLE order_accessories (
                             id BIGSERIAL PRIMARY KEY,
                             order_id BIGINT NOT NULL,
                             accessory_id BIGINT NOT NULL,
                             unit_price DECIMAL(10, 2) NOT NULL,
                             quantity INT NOT NULL,
                             total_price DECIMAL(10, 2) NOT NULL,

                             CONSTRAINT fk_order_accessories_orders
                                 FOREIGN KEY (order_id)
                                     REFERENCES orders (id)
                                     ON DELETE CASCADE
);
