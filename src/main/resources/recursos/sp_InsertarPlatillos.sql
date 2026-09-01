DROP PROCEDURE IF EXISTS `sp_InsertarPlatillos`;

DELIMITER $$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_InsertarPlatillos`(
    IN v_nombre VARCHAR(100), 
    IN v_precio DECIMAL(10,2), 
    IN v_cantidad INT, 
    IN v_idCateg INT,  
    OUT v_idPlatillo INT
)
BEGIN
    INSERT INTO platillo (nombre, precio, cantidad, idCateg)
    VALUES (v_nombre, v_precio, v_cantidad, v_idCateg);
    
    SET v_idPlatillo = LAST_INSERT_ID();
END$$

DELIMITER ;