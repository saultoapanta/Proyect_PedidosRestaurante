DROP PROCEDURE IF EXISTS `sp_ObtenerCategoria`;

DELIMITER $$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_ObtenerCategoria`()
BEGIN
    SELECT idcateg, nombre_cate
    FROM categoria;
END$$

DELIMITER ;
