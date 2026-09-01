DROP PROCEDURE IF EXISTS `sp_EstadoPlatillo`;

DELIMITER $$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_EstadoPlatillo`(
    IN p_idPlatillo INT, 
    IN p_estado VARCHAR(20), 
    OUT p_filasAfectadas INT
)
BEGIN
    UPDATE platillo
    SET estado = p_estado
    WHERE idplatillo = p_idPlatillo;

    SET p_filasAfectadas = ROW_COUNT();
END$$

DELIMITER ;

