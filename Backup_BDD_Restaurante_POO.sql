-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: restaurante
-- ------------------------------------------------------
-- Server version	9.6.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ 'd0916d63-5075-11f1-b958-e073e7effac6:1-2070';

--
-- Table structure for table `audit_platillo`
--

DROP TABLE IF EXISTS `audit_platillo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `audit_platillo` (
  `id_auditoria` int NOT NULL AUTO_INCREMENT,
  `id_platillo` int NOT NULL,
  `nombre_platillo` varchar(100) DEFAULT NULL,
  `precio_anterior` decimal(10,2) DEFAULT NULL,
  `precio_nuevo` decimal(10,2) DEFAULT NULL,
  `fecha_cambio` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_auditoria`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `audit_platillo`
--

LOCK TABLES `audit_platillo` WRITE;
/*!40000 ALTER TABLE `audit_platillo` DISABLE KEYS */;
INSERT INTO `audit_platillo` VALUES (1,16,'Brownie de Chocolate ',1.75,2.25,'2026-08-31 23:08:07');
/*!40000 ALTER TABLE `audit_platillo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `categoria`
--

DROP TABLE IF EXISTS `categoria`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categoria` (
  `idCateg` int NOT NULL AUTO_INCREMENT,
  `nombre_cate` varchar(10) NOT NULL,
  PRIMARY KEY (`idCateg`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categoria`
--

LOCK TABLES `categoria` WRITE;
/*!40000 ALTER TABLE `categoria` DISABLE KEYS */;
INSERT INTO `categoria` VALUES (1,'Comida'),(2,'Bebida'),(3,'Postre');
/*!40000 ALTER TABLE `categoria` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `detalle_orden`
--

DROP TABLE IF EXISTS `detalle_orden`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_orden` (
  `id_detalle` int NOT NULL AUTO_INCREMENT,
  `cantidad` int NOT NULL,
  `subtotal` decimal(10,2) NOT NULL,
  `notas_preparacion` varchar(200) DEFAULT NULL,
  `id_orden` int NOT NULL,
  `idPlatillo` int NOT NULL,
  PRIMARY KEY (`id_detalle`),
  KEY `id_orden` (`id_orden`),
  KEY `idPlatillo` (`idPlatillo`),
  CONSTRAINT `detalle_orden_ibfk_1` FOREIGN KEY (`id_orden`) REFERENCES `orden` (`id_orden`) ON DELETE CASCADE,
  CONSTRAINT `detalle_orden_ibfk_2` FOREIGN KEY (`idPlatillo`) REFERENCES `platillo` (`idplatillo`)
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detalle_orden`
--

LOCK TABLES `detalle_orden` WRITE;
/*!40000 ALTER TABLE `detalle_orden` DISABLE KEYS */;
INSERT INTO `detalle_orden` VALUES (1,2,17.00,'Sin cebolla',1,1),(2,1,6.00,NULL,2,2),(3,2,11.00,'Extra queso',3,7),(4,2,7.00,'sin vasos',14,14),(5,1,4.00,'sin vasos',14,11),(6,3,12.00,'sin vasos',14,11),(7,3,27.00,'',15,4),(8,3,8.25,'',15,21),(9,2,7.00,'sin azucar',16,14),(10,2,9.00,'pastel sin nueces, alergico',17,13),(11,3,13.50,'gelatina de fresa',18,17),(12,3,2.85,'gelatina de fresa',18,18),(13,3,6.75,'',19,16),(14,3,2.85,'',19,18),(15,3,8.55,'jugo sin azucar',20,9),(16,2,15.00,'jugo sin azucar',20,2),(17,3,13.50,'dos platos extra',21,1),(18,2,15.00,'dos platos extra',21,2),(19,4,9.00,'pizza sin cebolla',22,16),(20,3,9.00,'pizza sin cebolla',22,15),(21,2,15.00,'pizza sin cebolla',22,2),(22,1,0.95,'pizza sin cebolla',22,18),(23,3,6.00,'',23,8),(24,3,6.75,'',23,10);
/*!40000 ALTER TABLE `detalle_orden` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `mesa`
--

DROP TABLE IF EXISTS `mesa`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `mesa` (
  `id_mesa` int NOT NULL AUTO_INCREMENT,
  `numero_mesa` int NOT NULL,
  `capacidad` varchar(20) NOT NULL,
  PRIMARY KEY (`id_mesa`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `mesa`
--

LOCK TABLES `mesa` WRITE;
/*!40000 ALTER TABLE `mesa` DISABLE KEYS */;
INSERT INTO `mesa` VALUES (1,1,'2 personas'),(2,2,'4 personas'),(3,3,'6 personas'),(4,4,'2 personas'),(5,5,'8 personas'),(6,6,'4 personas'),(7,7,'10 personas'),(8,8,'2 personas'),(9,9,'6 personas'),(10,10,'4 personas'),(11,11,'12 personas'),(12,12,'8 personas'),(13,13,'2 personas'),(14,14,'6 personas'),(15,15,'4 personas'),(16,1,'2 personas'),(17,2,'4 personas'),(18,3,'6 personas');
/*!40000 ALTER TABLE `mesa` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orden`
--

DROP TABLE IF EXISTS `orden`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orden` (
  `id_orden` int NOT NULL AUTO_INCREMENT,
  `estado` varchar(30) NOT NULL,
  `fecha_hora` datetime DEFAULT CURRENT_TIMESTAMP,
  `subtotal` decimal(10,2) NOT NULL DEFAULT '0.00',
  `tipo_descuento` varchar(50) DEFAULT 'SinDescuento',
  `monto_descuento` decimal(10,2) DEFAULT '0.00',
  `total` decimal(10,2) NOT NULL DEFAULT '0.00',
  `idEmpleado` int NOT NULL,
  `id_mesa` int NOT NULL,
  PRIMARY KEY (`id_orden`),
  KEY `idEmpleado` (`idEmpleado`),
  KEY `id_mesa` (`id_mesa`),
  CONSTRAINT `orden_ibfk_1` FOREIGN KEY (`idEmpleado`) REFERENCES `usuario` (`idEmpleado`),
  CONSTRAINT `orden_ibfk_2` FOREIGN KEY (`id_mesa`) REFERENCES `mesa` (`id_mesa`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orden`
--

LOCK TABLES `orden` WRITE;
/*!40000 ALTER TABLE `orden` DISABLE KEYS */;
INSERT INTO `orden` VALUES (1,'Mesa','2026-08-24 09:58:30',15.00,'SinDescuento',0.00,15.00,2,1),(2,'Llevar','2026-08-24 09:58:30',20.00,'DescuentoEmpleado',2.00,18.00,3,2),(3,'Delivery','2026-08-24 09:58:30',25.00,'DescuentoFrecuente',5.00,20.00,4,4),(4,'Delivery','2026-08-30 21:39:14',16.95,'Empleado',2.54,14.41,2,3),(5,'Llevar','2026-08-30 21:43:44',9.75,'Empleado',1.46,8.29,2,3),(6,'Mesa','2026-08-30 21:47:16',37.75,'No Aplica',0.00,37.75,7,11),(7,'Delivery','2026-08-30 21:50:08',23.75,'Frecuente',2.38,21.38,4,5),(8,'Llevar','2026-08-30 21:56:27',19.00,'Frecuente',1.90,17.10,3,4),(9,'Llevar','2026-08-30 22:04:10',6.05,'No Aplica',0.00,6.05,5,5),(10,'Delivery','2026-08-30 22:11:22',78.10,'Frecuente',7.81,70.29,4,5),(11,'Delivery','2026-08-30 22:20:31',8.25,'No Aplica',0.00,8.25,2,4),(12,'Mesa','2026-08-30 22:36:56',60.95,'Frecuente',6.10,54.86,5,2),(13,'Llevar','2026-08-30 22:40:07',11.25,'Empleado',1.69,9.56,5,5),(14,'Llevar','2026-08-30 23:51:08',23.00,'Frecuente',2.30,20.70,2,3),(15,'Mesa','2026-08-31 00:19:14',35.25,'Frecuente',3.53,31.73,7,1),(16,'Llevar','2026-08-31 08:48:39',7.00,'Empleado',1.05,5.95,2,3),(17,'Mesa','2026-08-31 09:19:45',9.00,'Frecuente',0.90,8.10,2,14),(18,'Llevar','2026-08-31 09:47:48',16.35,'No Aplica',0.00,16.35,7,15),(19,'Delivery','2026-08-31 23:47:51',9.60,'Frecuente',0.96,8.64,4,3),(20,'Llevar','2026-08-31 23:53:53',23.55,'Frecuente',2.36,21.20,7,3),(21,'Llevar','2026-08-31 23:58:30',28.50,'Empleado',4.27,24.23,2,14),(22,'Delivery','2026-09-01 00:22:02',33.95,'Empleado',5.09,28.86,2,4),(23,'Mesa','2026-09-01 09:05:31',12.75,'No Aplica',0.00,12.75,2,4);
/*!40000 ALTER TABLE `orden` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `platillo`
--

DROP TABLE IF EXISTS `platillo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `platillo` (
  `idplatillo` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `precio` decimal(10,2) NOT NULL,
  `cantidad` int DEFAULT '0',
  `idcateg` int DEFAULT NULL,
  `estado` varchar(10) NOT NULL DEFAULT 'activo',
  PRIMARY KEY (`idplatillo`),
  KEY `fk_categoria` (`idcateg`),
  CONSTRAINT `fk_categoria` FOREIGN KEY (`idcateg`) REFERENCES `categoria` (`idCateg`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `platillo`
--

LOCK TABLES `platillo` WRITE;
/*!40000 ALTER TABLE `platillo` DISABLE KEYS */;
INSERT INTO `platillo` VALUES (1,'Hamburguesa Clásica con Papas',4.50,9,1,'Activo'),(2,'Pizza Pepperoni Mediana',7.50,8,1,'Activo'),(3,'Tacos de Carne Asada (3 uds)',4.50,15,1,'Activo'),(4,'Alitas de Pollo BBQ (8 uds)',9.00,8,1,'Activo'),(5,'Ceviche de camaron',5.65,10,1,'Activo'),(6,'Ceviche de concha ',6.50,10,1,'activo'),(7,'Sopa de Mariscos',6.75,15,1,'Activo'),(8,'Coca-Cola 500ml',2.00,5,2,'Activo'),(9,'Jugo de Fresa',2.85,12,2,'activo'),(10,'Limonada Imperial',2.25,8,2,'activo'),(11,'Cerveza Artesanal 330ml',4.30,8,2,'activo'),(12,'Café Americano Hot',1.80,15,2,'activo'),(13,'Pastel de Chocolate Belgica',4.50,8,3,'activo'),(14,'Pie de Limón',3.50,2,3,'activo'),(15,'Cerveza Club',3.00,15,2,'Inactivo'),(16,'Brownie de Chocolate ',2.25,9,3,'activo'),(17,'Pastel de Chocolate Belgica',4.50,15,3,'activo'),(18,'Gelatina',0.95,9,3,'activo'),(19,'Gelatina de Mora',0.75,20,3,'activo'),(20,'Torta de zanahoria',2.50,10,3,'activo'),(21,'Guitig 100ml',2.75,8,2,'activo');
/*!40000 ALTER TABLE `platillo` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`localhost`*/ /*!50003 TRIGGER `trg_audit_platillo_update` AFTER UPDATE ON `platillo` FOR EACH ROW begin
    -- se dispara si cambio el precio 
    if (old.precio <> new.precio) then
        insert into audit_platillo (id_platillo,nombre_platillo,precio_anterior,precio_nuevo,fecha_cambio)
        
        values (old.idplatillo, old.nombre,old.precio,new.precio,now());
    end if;
end */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `idEmpleado` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(30) NOT NULL,
  `rol` varchar(20) NOT NULL,
  `usuario` varchar(30) NOT NULL,
  `clave` varchar(100) NOT NULL,
  PRIMARY KEY (`idEmpleado`),
  UNIQUE KEY `usuario` (`usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'Carlos Mendoza','admin','cmendoza','admin'),(2,'Ana López','mesero','alopez','12345'),(3,'Luis Gómez','mesero','lgomez','01234'),(4,'María Torres','mesero','mtorres','02345'),(5,'Jorge Ramírez','mesero','jramirez','03456'),(7,'Gabriel Romero','mesero','gromero','04567');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Temporary view structure for view `view_resumen_ordenes_detallado`
--

DROP TABLE IF EXISTS `view_resumen_ordenes_detallado`;
/*!50001 DROP VIEW IF EXISTS `view_resumen_ordenes_detallado`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `view_resumen_ordenes_detallado` AS SELECT 
 1 AS `id_orden`,
 1 AS `estado_orden`,
 1 AS `numero_mesa`,
 1 AS `capacidad_mesa`,
 1 AS `mesero`,
 1 AS `total_items_diferentes`,
 1 AS `cantidad_total_productos`,
 1 AS `resumen_platillos`,
 1 AS `subtotal`,
 1 AS `monto_descuento`,
 1 AS `total`*/;
SET character_set_client = @saved_cs_client;

--
-- Dumping events for database 'restaurante'
--

--
-- Dumping routines for database 'restaurante'
--
/*!50003 DROP PROCEDURE IF EXISTS `sp_ActualizarPlatillo` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_ActualizarPlatillo`(IN p_idPlatillo INT, IN p_nombre VARCHAR(100), IN p_precio DECIMAL(10,2), IN p_cantidad INT, in p_idCateg int, OUT p_filasAfectadas INT)
BEGIN
    UPDATE platillo
    SET nombre = p_nombre,
        precio = p_precio,
        cantidad = p_cantidad,
        idcateg = p_idCateg
    WHERE idplatillo = p_idPlatillo;
    SET p_filasAfectadas = ROW_COUNT();
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_EstadoPlatillo` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_EstadoPlatillo`(IN p_idPlatillo INT, IN p_estado VARCHAR(20), OUT p_filasAfectadas INT)
BEGIN
    UPDATE platillo
    SET estado = p_estado
    WHERE idplatillo = p_idPlatillo;

    SET p_filasAfectadas = ROW_COUNT();
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_InsertarDetalleOrden` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_InsertarDetalleOrden`(IN p_cantidad INT, IN p_subtotal DECIMAL(10,2), IN p_notas VARCHAR(255), IN p_idOrden INT,IN p_idPlatillo INT, OUT p_idDetalleGenerado INT)
BEGIN
    INSERT INTO detalle_orden (cantidad, subtotal, notas_preparacion, id_orden, idPlatillo)
    VALUES (p_cantidad, p_subtotal, p_notas, p_idOrden, p_idPlatillo);
 
    SET p_idDetalleGenerado = LAST_INSERT_ID();
    UPDATE platillo
    SET cantidad = cantidad - p_cantidad
    WHERE idplatillo = p_idPlatillo;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_insertarOrden` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_insertarOrden`(in p_estado varchar(20), in p_subtotal decimal(10,2), in p_tipoDescuento varchar(30), in p_montoDescuento decimal(10,2), in p_total decimal(10,2), in p_idEmpleado int, in p_idMesa int, out p_idOrden int)
BEGIN
    INSERT INTO orden (estado, subtotal, tipo_descuento, monto_descuento, total, idEmpleado, id_mesa)
    values(p_estado, p_subtotal, p_tipoDescuento, p_montoDescuento, p_total, p_idEmpleado, p_idMesa);

    set p_idOrden = LAST_INSERT_ID();

end ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_InsertarPlatillos` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_InsertarPlatillos`(in v_nombre VARCHAR(100), in v_precio DECIMAL(10,2), in v_cantidad int, in v_idCateg INT,  OUT v_idPlatillo INT)
BEGIN
    INSERT INTO platillo (nombre, precio, cantidad, idCateg)
    VALUES (v_nombre, v_precio, v_cantidad, v_idCateg);
     SET v_idPlatillo = LAST_INSERT_ID();
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_ObtenerCategoria` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_ObtenerCategoria`()
BEGIN
    SELECT idcateg, nombre_cate
    FROM categoria;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_ObtenerMesas` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_ObtenerMesas`()
BEGIN
    SELECT id_mesa,	numero_mesa, capacidad
    FROM mesa;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_ObtenerPlatillos` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_ObtenerPlatillos`()
BEGIN
    SELECT p.idplatillo, p.nombre, p.precio, p.cantidad, c.nombre_cate, p.estado 
	FROM platillo p 
	JOIN categoria c ON p.idcateg = c.idCateg;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_ObtenerPlatillosCate` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_ObtenerPlatillosCate`(IN p_idcateg INT)
BEGIN
    SELECT * FROM platillo 
    WHERE idcateg = p_idcateg;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_ObtenerUsuario` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_ObtenerUsuario`()
BEGIN
    SELECT idEmpleado, nombre, rol, usuario, clave
    FROM usuario;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_reportesVentaPlatillo` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_reportesVentaPlatillo`(
    IN p_fecha_inicio DATE,
    IN p_idEmpleado INT,
    IN p_idPlatillo INT
)
BEGIN
    DECLARE v_fecha_fin DATE;
    -- Captura automáticamente la fecha y hora exacta del sistema
    SET v_fecha_fin = NOW();

    SELECT 
        p_fecha_inicio AS fecha_inicio,
        v_fecha_fin AS fecha_fin,
        u.idEmpleado,
        u.nombre AS mesero,
        p.nombre AS platillo,
        COALESCE(SUM(d.cantidad), 0) AS cantidad_total,
        COALESCE(SUM(d.subtotal), 0) AS total_ventas
    FROM orden o
    INNER JOIN detalle_orden d ON o.id_orden = d.id_orden
    INNER JOIN platillo p ON d.idPlatillo = p.idplatillo
    INNER JOIN usuario u ON o.idEmpleado = u.idEmpleado
    WHERE o.fecha_hora BETWEEN p_fecha_inicio AND v_fecha_fin
      AND (p_idEmpleado IS NULL OR p_idEmpleado = 0 OR o.idEmpleado = p_idEmpleado)
      AND (p_idPlatillo IS NULL OR p_idPlatillo = 0 OR p.idplatillo = p_idPlatillo)
    GROUP BY u.idEmpleado, u.nombre, p.idplatillo, p.nombre
    ORDER BY total_ventas DESC;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 DROP PROCEDURE IF EXISTS `sp_validar_login` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_validar_login`(IN p_usuario VARCHAR(30), IN p_clave VARCHAR(100), OUT p_mensaje VARCHAR(100), OUT p_es_valido BOOLEAN, OUT p_rol VARCHAR(20), OUT p_idUsuario int)
BEGIN
    DECLARE v_rol VARCHAR(20) DEFAULT NULL;
	DECLARE v_id INT DEFAULT NULL;

    -- Validar credenciales para usuarios con rol 'cajero' o 'mesero'
    SELECT idEmpleado, rol INTO v_id, v_rol
    FROM usuario
    WHERE usuario = p_usuario 
      AND clave = p_clave 
      AND LOWER(rol) IN ('admin', 'mesero')
    LIMIT 1;

    -- Evaluación del resultado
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
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Final view structure for view `view_resumen_ordenes_detallado`
--

/*!50001 DROP VIEW IF EXISTS `view_resumen_ordenes_detallado`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`root`@`localhost` SQL SECURITY DEFINER */
/*!50001 VIEW `view_resumen_ordenes_detallado` AS select `o`.`id_orden` AS `id_orden`,`o`.`estado` AS `estado_orden`,`m`.`numero_mesa` AS `numero_mesa`,`m`.`capacidad` AS `capacidad_mesa`,`u`.`nombre` AS `mesero`,count(`d`.`id_detalle`) AS `total_items_diferentes`,coalesce(sum(`d`.`cantidad`),0) AS `cantidad_total_productos`,group_concat(concat(`p`.`nombre`,' (x',`d`.`cantidad`,')') separator ', ') AS `resumen_platillos`,`o`.`subtotal` AS `subtotal`,`o`.`monto_descuento` AS `monto_descuento`,`o`.`total` AS `total` from ((((`orden` `o` join `mesa` `m` on((`o`.`id_mesa` = `m`.`id_mesa`))) join `usuario` `u` on((`o`.`idEmpleado` = `u`.`idEmpleado`))) left join `detalle_orden` `d` on((`o`.`id_orden` = `d`.`id_orden`))) left join `platillo` `p` on((`d`.`idPlatillo` = `p`.`idplatillo`))) group by `o`.`id_orden`,`o`.`estado`,`m`.`numero_mesa`,`m`.`capacidad`,`u`.`nombre`,`o`.`subtotal`,`o`.`monto_descuento`,`o`.`total` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-09-01 17:10:39
