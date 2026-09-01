DROP PROCEDURE IF EXISTS `sp_ObtenerPlatillosCate`;

DELIMITER $$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_ObtenerPlatillosCate`(
    IN p_idcateg INT
)
BEGIN
    SELECT * 
    FROM platillo 
    WHERE idcateg = p_idcateg;
END$$

DELIMITER ;
