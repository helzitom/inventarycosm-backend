CREATE TABLE categorias (
                            id          BIGSERIAL PRIMARY KEY,
                            nombre      VARCHAR(255) NOT NULL UNIQUE,
                            descripcion VARCHAR(255)
);

CREATE TABLE productos (
                           id                BIGSERIAL PRIMARY KEY,
                           sku               VARCHAR(255) NOT NULL UNIQUE,
                           nombre            VARCHAR(255) NOT NULL,
                           marca             VARCHAR(255),
                           categoria_id      BIGINT NOT NULL REFERENCES categorias(id),
                           precio_venta      NUMERIC(10,2) NOT NULL CHECK (precio_venta > 0),
                           costo             NUMERIC(10,2) NOT NULL CHECK (costo >= 0),
                           stock_actual      INTEGER NOT NULL DEFAULT 0 CHECK (stock_actual >= 0),
                           stock_minimo      INTEGER NOT NULL CHECK (stock_minimo >= 0),
                           fecha_vencimiento DATE,
                           activo            BOOLEAN NOT NULL DEFAULT TRUE,
                           creado_en         TIMESTAMP NOT NULL,
                           actualizado_en    TIMESTAMP
);

CREATE INDEX idx_productos_categoria ON productos(categoria_id);

CREATE TABLE movimientos_inventario (
                                        id          BIGSERIAL PRIMARY KEY,
                                        producto_id BIGINT NOT NULL REFERENCES productos(id),
                                        tipo        VARCHAR(20) NOT NULL CHECK (tipo IN ('ENTRADA', 'SALIDA', 'AJUSTE')),
                                        cantidad    INTEGER NOT NULL CHECK (cantidad > 0),
                                        motivo      VARCHAR(255),
                                        fecha       TIMESTAMP NOT NULL
);

CREATE INDEX idx_movimientos_producto ON movimientos_inventario(producto_id);