DROP PROCEDURE IF EXISTS `sp_validar_login`;

DELIMITER $$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_validar_login`(
    IN p_usuario VARCHAR(30), 
    IN p_clave VARCHAR(100), 
    OUT p_mensaje VARCHAR(100), 
    OUT p_es_valido BOOLEAN, 
    OUT p_rol VARCHAR(20), 
    OUT p_idUsuario INT
)
BEGIN
    DECLARE v_rol VARCHAR(20) DEFAULT NULL;
    DECLARE v_id INT DEFAULT NULL;

    SELECT idEmpleado, rol INTO v_id, v_rol
    FROM usuario
    WHERE usuario = p_usuario 
      AND clave = p_clave 
      AND LOWER(rol) IN ('admin', 'mesero')
    LIMIT 1;

    IF v_rol IS NOT NULL THEN
        SET p_mensaje = CONCAT('Inicio de sesión exitoso. Bienvenido(a) [', v_rol, '].');
        SET p_es_valido = TRUE;
        SET p_rol = v_rol;
        SET p_idUsuario = v_id;
    ELSE
        SET p_mensaje = 'No posee credenciales válidas';
        SET p_es_valido = FALSE;
        SET p_rol = NULL;
        SET p_idUsuario = NULL;
    END IF;
END$$

DELIMITER ;