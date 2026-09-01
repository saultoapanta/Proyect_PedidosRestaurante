DROP TRIGGER IF EXISTS `trg_audit_platillo_update`;

DELIMITER $$

CREATE TRIGGER `trg_audit_platillo_update` 
AFTER UPDATE ON `platillo` 
FOR EACH ROW 
BEGIN
    -- Se dispara si cambió el precio del platillo
    IF (OLD.precio <> NEW.precio) THEN
        INSERT INTO audit_platillo (
            id_platillo, 
            nombre_platillo, 
            precio_anterior, 
            precio_nuevo, 
            fecha_cambio
        )
        VALUES (
            OLD.idplatillo, 
            OLD.nombre, 
            OLD.precio, 
            NEW.precio, 
            NOW()
        );
    END IF;
END$$

DELIMITER ;