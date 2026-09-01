DROP PROCEDURE IF EXISTS `sp_reportesVentaPlatillo`;

DELIMITER $$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_reportesVentaPlatillo`(
    IN p_fecha_inicio DATE,
    IN p_idEmpleado INT,
    IN p_idPlatillo INT
)
BEGIN
    DECLARE v_fecha_fin DATE;
    SET v_fecha_fin = NOW();

    SELECT 
        p_fecha_inicio AS fecha_inicio,
        v_fecha_fin AS fecha_fin,
        u.idEmpleado,
        u.nombre AS mesero,
        p.nombre AS platillo,
        COALESCE(SUM(d.cantidad), 0) AS cantidad_total,
        COALESCE(SUM(d.subtotal), 0) AS total_ventas
    FROM orden o
    INNER JOIN detalle_orden d ON o.id_orden = d.id_orden
    INNER JOIN platillo p ON d.idPlatillo = p.idplatillo
    INNER JOIN usuario u ON o.idEmpleado = u.idEmpleado
    WHERE o.fecha_hora BETWEEN p_fecha_inicio AND v_fecha_fin
      AND (p_idEmpleado IS NULL OR p_idEmpleado = 0 OR o.idEmpleado = p_idEmpleado)
      AND (p_idPlatillo IS NULL OR p_idPlatillo = 0 OR p.idplatillo = p_idPlatillo)
    GROUP BY u.idEmpleado, u.nombre, p.idplatillo, p.nombre
    ORDER BY total_ventas DESC;
END$$

DELIMITER ;