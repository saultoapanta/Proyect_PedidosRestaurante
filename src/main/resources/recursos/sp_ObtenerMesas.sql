DROP PROCEDURE IF EXISTS `sp_ObtenerMesas`;

DELIMITER $$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_ObtenerMesas`()
BEGIN
    SELECT id_mesa, numero_mesa, capacidad
    FROM mesa;
END$$

DELIMITER ;
