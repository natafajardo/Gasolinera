USE gasolinera;

DROP TRIGGER IF EXISTS impedir_ultimo_surtidor;

DELIMITER $$

CREATE TRIGGER impedir_ultimo_surtidor
BEFORE DELETE ON surtidores
FOR EACH ROW
BEGIN
    IF (
        SELECT COUNT(*)
        FROM surtidores
        WHERE codigo_estacion = OLD.codigo_estacion
    ) <= 1 THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT =
                'No se puede retirar el ultimo surtidor de una estacion';
    END IF;
END$$

DELIMITER ;
