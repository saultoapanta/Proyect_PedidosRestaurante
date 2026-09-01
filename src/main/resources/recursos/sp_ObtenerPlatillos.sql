DROP PROCEDURE IF EXISTS `sp_ObtenerPlatillos`;

DELIMITER $$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_ObtenerPlatillos`()
BEGIN
    SELECT p.idplatillo, p.nombre, p.precio, p.cantidad, c.nombre_cate, p.estado 
    FROM platillo p 
    JOIN categoria c ON p.idcateg = c.idCateg;
END$$

DELIMITER ;