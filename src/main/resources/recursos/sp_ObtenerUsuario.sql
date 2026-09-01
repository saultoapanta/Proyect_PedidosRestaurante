DROP PROCEDURE IF EXISTS `sp_ObtenerUsuario`;

DELIMITER $$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_ObtenerUsuario`()
BEGIN
    SELECT idEmpleado, nombre, rol, usuario, clave
    FROM usuario;
END$$

DELIMITER ;
