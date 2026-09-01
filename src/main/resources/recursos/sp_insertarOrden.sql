DROP PROCEDURE IF EXISTS `sp_insertarOrden`;

DELIMITER $$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_insertarOrden`(
    IN p_estado VARCHAR(20), 
    IN p_subtotal DECIMAL(10,2), 
    IN p_tipoDescuento VARCHAR(30), 
    IN p_montoDescuento DECIMAL(10,2), 
    IN p_total DECIMAL(10,2), 
    IN p_idEmpleado INT, 
    IN p_idMesa INT, 
    OUT p_idOrden INT
)
BEGIN
    INSERT INTO orden (estado, subtotal, tipo_descuento, monto_descuento, total, idEmpleado, id_mesa)
    VALUES (p_estado, p_subtotal, p_tipoDescuento, p_montoDescuento, p_total, p_idEmpleado, p_idMesa);

    SET p_idOrden = LAST_INSERT_ID();
END$$

DELIMITER ;
