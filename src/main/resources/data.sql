
-- Parcela
INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo, usuario_id)
VALUES ('Los Llanos', 'Cuevas del Almanzora', 12.50, 'OLIVAR', 1);

INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo, usuario_id)
VALUES ('Cortijo Alto', 'Huércal-Overa', 8.75, 'ALMENDRO', 1);

INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo, usuario_id)
VALUES ('El Saltador', 'Pulpí', 3.20, 'LECHUGAS', 1);

INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo, usuario_id)
VALUES ('Vega del Antas', 'Vera', 5.00, 'CITRICOS', 1);

INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo, usuario_id)
VALUES ('Loma de Zurgena', 'Zurgena', 15.30, 'PISTACHO', 1);

INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo, usuario_id)
VALUES ('La Ballabona', 'Antas', 4.10, 'VINEDO', 1);

-- Sensores
INSERT INTO sensors (name, model, unidad_medida, estado, tipo_sensor, latitud, longitud, parcela_id, codigo, fecha_instalacion)
VALUES ('RaizGuard', 'HS-100', '%', 'ACTIVO', 'HUMEDAD', 37.35, -1.92, 1, 'HS-01', '2025-03-10');

INSERT INTO sensors (name, model, unidad_medida, estado, tipo_sensor, latitud, longitud, parcela_id, codigo, fecha_instalacion)
VALUES ('Sensor1', 'TA-100', '°C', 'ACTIVO', 'TEMPERATURA', 37.35, -1.92, 1, 'TA-01', '2025-04-15');

INSERT INTO sensors (name, model, unidad_medida, estado, tipo_sensor, latitud, longitud, parcela_id, codigo, fecha_instalacion)
VALUES ('Pulsador', 'HS-100', '%', 'ACTIVO', 'HUMEDAD', 37.30, -1.95, 2, 'HS-02', '2025-05-20');

INSERT INTO sensors  (name, model, unidad_medida, estado, tipo_sensor, latitud, longitud, parcela_id, codigo, fecha_instalacion)
VALUES ('Mi sensor nuevo', 'TA-100', '°C', 'ACTIVO', 'TEMPERATURA', 37.40, -1.88, 3, 'TA-02', '2025-06-01');

INSERT INTO sensors  (name, model, unidad_medida, estado, tipo_sensor, latitud, longitud, parcela_id, codigo, fecha_instalacion)
VALUES ('Sensor magnético', 'HS-100', '%', 'ACTIVO', 'HUMEDAD', 37.25, -1.90, 4, 'HS-03', '2025-07-12');

-- Producciones
INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('ACEITUNA', 18500.0, '2025-11-18', 'EXTRA', 1);

INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('ACEITUNA', 9200.0, '2025-12-05', 'PRIMERA', 1);

INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('NARANJA', 12400.0, '2026-01-22', 'PRIMERA', 4);

INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('LIMON', 6300.0, '2026-02-10', 'SEGUNDA', 4);

INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('TOMATE', 4100.0, '2026-04-03', 'EXTRA', 3);

INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('PIMIENTO', 3650.0, '2026-05-14', 'PRIMERA', 3);

INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('ALMENDRA', 2850.0, '2026-08-27', 'EXTRA', 2);

INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('UVA', 7800.0, '2026-09-08', 'PRIMERA', 6);

INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('PISTACHO', 1950.0, '2026-09-21', 'EXTRA', 5);

INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('ALMENDRA', 1400.0, '2026-09-30', 'SEGUNDA', 2);