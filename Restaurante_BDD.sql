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

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ 'd0916d63-5075-11f1-b958-e073e7effac6:1-2028';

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
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detalle_orden`
--

LOCK TABLES `detalle_orden` WRITE;
/*!40000 ALTER TABLE `detalle_orden` DISABLE KEYS */;
INSERT INTO `detalle_orden` VALUES (1,2,17.00,'Sin cebolla',1,1),(2,1,6.00,NULL,2,2),(3,2,11.00,'Extra queso',3,7),(4,2,7.00,'sin vasos',14,14),(5,1,4.00,'sin vasos',14,11),(6,3,12.00,'sin vasos',14,11),(7,3,27.00,'',15,4),(8,3,8.25,'',15,21),(9,2,7.00,'sin azucar',16,14),(10,2,9.00,'pastel sin nueces, alergico',17,13),(11,3,13.50,'gelatina de fresa',18,17),(12,3,2.85,'gelatina de fresa',18,18);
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
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orden`
--

LOCK TABLES `orden` WRITE;
/*!40000 ALTER TABLE `orden` DISABLE KEYS */;
INSERT INTO `orden` VALUES (1,'Mesa','2026-08-24 09:58:30',15.00,'SinDescuento',0.00,15.00,2,1),(2,'Llevar','2026-08-24 09:58:30',20.00,'DescuentoEmpleado',2.00,18.00,3,2),(3,'Delivery','2026-08-24 09:58:30',25.00,'DescuentoFrecuente',5.00,20.00,4,4),(4,'Delivery','2026-08-30 21:39:14',16.95,'Empleado',2.54,14.41,2,3),(5,'Llevar','2026-08-30 21:43:44',9.75,'Empleado',1.46,8.29,2,3),(6,'Mesa','2026-08-30 21:47:16',37.75,'No Aplica',0.00,37.75,7,11),(7,'Delivery','2026-08-30 21:50:08',23.75,'Frecuente',2.38,21.38,4,5),(8,'Llevar','2026-08-30 21:56:27',19.00,'Frecuente',1.90,17.10,3,4),(9,'Llevar','2026-08-30 22:04:10',6.05,'No Aplica',0.00,6.05,5,5),(10,'Delivery','2026-08-30 22:11:22',78.10,'Frecuente',7.81,70.29,4,5),(11,'Delivery','2026-08-30 22:20:31',8.25,'No Aplica',0.00,8.25,2,4),(12,'Mesa','2026-08-30 22:36:56',60.95,'Frecuente',6.10,54.86,5,2),(13,'Llevar','2026-08-30 22:40:07',11.25,'Empleado',1.69,9.56,5,5),(14,'Llevar','2026-08-30 23:51:08',23.00,'Frecuente',2.30,20.70,2,3),(15,'Mesa','2026-08-31 00:19:14',35.25,'Frecuente',3.53,31.73,7,1),(16,'Llevar','2026-08-31 08:48:39',7.00,'Empleado',1.05,5.95,2,3),(17,'Mesa','2026-08-31 09:19:45',9.00,'Frecuente',0.90,8.10,2,14),(18,'Llevar','2026-08-31 09:47:48',16.35,'No Aplica',0.00,16.35,7,15);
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
INSERT INTO `platillo` VALUES (1,'Hamburguesa Clásica con Papas',4.50,12,1,'Activo'),(2,'Pizza Pepperoni Mediana',7.50,14,1,'Activo'),(3,'Tacos de Carne Asada (3 uds)',4.50,15,1,'Activo'),(4,'Alitas de Pollo BBQ (8 uds)',9.00,8,1,'Activo'),(5,'Ceviche de camaron',5.65,10,1,'Activo'),(6,'Ceviche de concha ',6.50,10,1,'activo'),(7,'Sopa de Mariscos',6.75,15,1,'Activo'),(8,'Coca-Cola 500ml',2.00,8,2,'Activo'),(9,'Jugo de Fresa',2.85,15,2,'activo'),(10,'Limonada Imperial',2.25,11,2,'activo'),(11,'Cerveza Artesanal 330ml',4.30,8,2,'activo'),(12,'Café Americano Hot',1.80,15,2,'activo'),(13,'Pastel de Chocolate Belgica',4.50,8,3,'activo'),(14,'Pie de Limón',3.50,2,3,'activo'),(15,'Cerveza Club',3.00,18,2,'Inactivo'),(16,'Brownie de Chocolate ',2.25,13,3,'activo'),(17,'Pastel de Chocolate Belgica',4.50,15,3,'activo'),(18,'Gelatina',0.95,10,3,'activo'),(19,'Gelatina de Mora',0.75,20,3,'activo'),(20,'Torta de zanahoria',2.50,10,3,'activo'),(21,'Guitig 100ml',2.75,8,2,'activo');
/*!40000 ALTER TABLE `platillo` ENABLE KEYS */;
UNLOCK TABLES;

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

-- Dump completed on 2026-08-31 23:11:13
