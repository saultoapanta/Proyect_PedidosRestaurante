DROP PROCEDURE IF EXISTS `sp_InsertarDetalleOrden`;

DELIMITER $$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_InsertarDetalleOrden`(
    IN p_cantidad INT, 
    IN p_subtotal DECIMAL(10,2), 
    IN p_notas VARCHAR(255), 
    IN p_idOrden INT,
    IN p_idPlatillo INT, 
    OUT p_idDetalleGenerado INT
)
BEGIN
    INSERT INTO detalle_orden (cantidad, subtotal, notas_preparacion, id_orden, idPlatillo)
    VALUES (p_cantidad, p_subtotal, p_notas, p_idOrden, p_idPlatillo);
 
    SET p_idDetalleGenerado = LAST_INSERT_ID();
    
    UPDATE platillo
    SET cantidad = cantidad - p_cantidad
    WHERE idplatillo = p_idPlatillo;
END$$

DELIMITER ;