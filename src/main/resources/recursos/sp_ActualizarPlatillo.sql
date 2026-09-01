DROP PROCEDURE IF EXISTS `sp_ActualizarPlatillo`;

DELIMITER $$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_ActualizarPlatillo`(
    IN p_idPlatillo INT, 
    IN p_nombre VARCHAR(100), 
    IN p_precio DECIMAL(10,2), 
    IN p_cantidad INT, 
    IN p_idCateg INT, 
    OUT p_filasAfectadas INT
)
BEGIN
    UPDATE platillo
    SET nombre = p_nombre,
        precio = p_precio,
        cantidad = p_cantidad,
        idcateg = p_idCateg
    WHERE idplatillo = p_idPlatillo;
    
    SET p_filasAfectadas = ROW_COUNT();
END$$

DELIMITER ;
