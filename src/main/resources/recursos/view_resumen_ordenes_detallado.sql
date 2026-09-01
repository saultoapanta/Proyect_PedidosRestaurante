DROP VIEW IF EXISTS `view_resumen_ordenes_detallado`;

CREATE VIEW `view_resumen_ordenes_detallado` AS 
SELECT 
    o.id_orden AS id_orden,
    o.estado AS estado_orden,
    m.numero_mesa AS numero_mesa,
    m.capacidad AS capacidad_mesa,
    u.nombre AS mesero,
    COUNT(d.id_detalle) AS total_items_diferentes,
    COALESCE(SUM(d.cantidad), 0) AS cantidad_total_productos,
    GROUP_CONCAT(CONCAT(p.nombre, ' (x', d.cantidad, ')') SEPARATOR ', ') AS resumen_platillos,
    o.subtotal AS subtotal,
    o.monto_descuento AS monto_descuento,
    o.total AS total
FROM orden o
JOIN mesa m ON o.id_mesa = m.id_mesa
JOIN usuario u ON o.idEmpleado = u.idEmpleado
LEFT JOIN detalle_orden d ON o.id_orden = d.id_orden
LEFT JOIN platillo p ON d.idPlatillo = p.idplatillo
GROUP BY 
    o.id_orden,
    o.estado,
    m.numero_mesa,
    m.capacidad,
    u.nombre,
    o.subtotal,
    o.monto_descuento,
    o.total;
