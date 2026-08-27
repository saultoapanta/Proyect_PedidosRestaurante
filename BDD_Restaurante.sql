create database restaurante;
create table categoria (
    idcateg int auto_increment primary key,
    nombre_cate varchar(10) not null
);

insert into categoria (nombre_cate) values
('Comida'),
('Bebida'),
('Postre');

-- ontener categoria en vez de slect*from ;
DELIMITER //
CREATE PROCEDURE sp_ObtenerCategoria()
BEGIN
    SELECT idcateg, nombre_cate
    FROM categoria;
END //
DELIMITER ;

select*from categoria;

/*
alter table platillo drop column categoria; -- eleminar una columna 
por si se olvida de colocar la FK en una tabla 
ALTER TABLE platillo ADD COLUMN idCateg INT;  1° paso agregar la columna
ALTER TABLE platillo ADD CONSTRAINT fk_categoria FOREIGN KEY (idCateg) REFERENCES categoria(idCateg);  2° agregar la FK
*/

-- ----------------------------------------------------------------------------------------------------------------------------
drop table if exists platillo;
create table platillo (
    idplatillo int auto_increment primary key,
    nombre varchar(100) not null,
    precio decimal(10, 2) not null,
    cantidad int default 0,
    idcateg int,
    constraint fk_categoria foreign key (idcateg) references categoria(idcateg)
);
alter table platillo add column estado varchar(10) not null;

insert into platillo (nombre, precio, cantidad, idcateg) values
('Hamburguesa Clásica con Papas', 8.50, 10, 1),
('Pizza Pepperoni Mediana', 12.00, 8, 1),
('Tacos de Carne Asada (3 uds)', 6.50, 10, 1),
('Alitas de Pollo BBQ (8 uds)', 9.00, 6, 1),
('Ensalada César con Pollo', 7.50, 13, 1),
('Ceviche de Camarón', 10.50, 7, 1),
('Sopa de Mariscos', 11.00, 15, 1),
('Coca-Cola 500ml', 2.00, 8, 2),
('Jugo Natural de Naranja', 2.50, 3, 2),
('Limonada Imperial', 2.25, 11, 2),
('Cerveza Artesanal 330ml', 4.00, 5, 2),
('Café Americano Hot', 1.80, 15, 2),
('Pastel de Chocolate Belgica', 4.50, 8, 3),
('Pie de Limón', 3.50, 2, 3),
('Helado Tradicional (3 bolas)', 3.00, 0, 3);

select p.nombre, p.precio, p.disponible, c.nombre_cate 
from platillo p 
join categoria c on p.idcateg = c.idcateg;

select * from platillo where idcateg = 2; -- postres
select * from platillo;
 
drop procedure if exists sp_InsertarPlatillos; 

-- insertar platillo
DELIMITER //
CREATE PROCEDURE sp_InsertarPlatillos(in v_nombre VARCHAR(100), in v_precio DECIMAL(10,2), in v_cantidad int, in v_idCateg INT,  OUT v_idPlatillo INT)
BEGIN
    INSERT INTO platillo (nombre, precio, cantidad, idCateg)
    VALUES (v_nombre, v_precio, v_cantidad, v_idCateg);
     SET v_idPlatillo = LAST_INSERT_ID();
END //
DELIMITER ;

-- ontener platillo en vez de slect*from platillo;
DROP PROCEDURE IF EXISTS sp_ObtenerPlatillos;
DELIMITER //
CREATE PROCEDURE sp_ObtenerPlatillos()
BEGIN
    SELECT p.idplatillo, p.nombre, p.precio, p.cantidad, c.nombre_cate, p.estado 
	FROM platillo p 
	JOIN categoria c ON p.idcateg = c.idCateg;
END //
DELIMITER ;

-- actualizar el platillo
DROP PROCEDURE IF EXISTS sp_ActualizarPlatillo;
DELIMITER //
CREATE PROCEDURE sp_ActualizarPlatillo(IN v_idPlatillo INT, IN v_nombre VARCHAR(100), IN v_precio DECIMAL(10,2), IN v_cantidad INT, OUT v_filasAfectadas INT)BEGIN
    UPDATE platillo
    SET nombre = v_nombre,
        precio = v_precio,
        cantidad = v_cantidad
    WHERE idplatillo = v_idPlatillo;
    SET v_filasAfectadas = ROW_COUNT();
END //
DELIMITER ;

select*from platillo;

-- ontener platillos por categoria 
DELIMITER //
CREATE PROCEDURE sp_ObtenerPlatillosCate(IN p_idcateg INT)
BEGIN
    SELECT * FROM platillo 
    WHERE idcateg = p_idcateg;
END //
DELIMITER ;

-- -----------------------------------------------------------------------------------------------------------------------------------------
-- empleado/mesero
truncate empleado;
select*from empleado;
CREATE TABLE usuario (
    idEmpleado INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(30) NOT NULL,
    rol VARCHAR(20) NOT NULL,
    usuario VARCHAR(30) NOT NULL UNIQUE,
    clave VARCHAR(100) NOT NULL
);

INSERT INTO usuario (nombre, rol, usuario, clave)
VALUES
	('Carlos Mendoza', 'cajero', 'cmendoza', 'cajero'),
	('Ana López', 'mesero', 'alopez', '12345'),
	('Luis Gómez', 'mesero', 'lgomez', '12345'),
	('María Torres', 'mesero', 'mtorres', '12345'),
	('Jorge Ramírez', 'mesero', 'jramirez', '12345');

select*from empleado;

-- ontener usuario en vez de slect*from ;
DELIMITER //
CREATE PROCEDURE sp_ObtenerUsuario()
BEGIN
    SELECT idEmpleado, nombre, rol, usuario, clave
    FROM usuario;
END //
DELIMITER ;

-- tabla orden 
CREATE TABLE orden (
    id_orden INT AUTO_INCREMENT PRIMARY KEY,
    estado VARCHAR(30) NOT NULL,
    fecha_hora DATETIME DEFAULT CURRENT_TIMESTAMP,
    subtotal DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    tipo_descuento VARCHAR(50) DEFAULT 'SinDescuento',
    monto_descuento DECIMAL(10,2) DEFAULT 0.00,
    total DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    idEmpleado INT NOT NULL,
    FOREIGN KEY (idEmpleado) REFERENCES usuario(idEmpleado),
    id_mesa  INT NOT NULL,
    foreign key (id_mesa) references mesa (id_mesa)
);

INSERT INTO orden (estado, subtotal, tipo_descuento, monto_descuento, total, idEmpleado, id_mesa)
VALUES
('Mesa', 15.00, 'SinDescuento', 0.00, 15.00, 2, 1),
('Llevar', 20.00, 'DescuentoEmpleado', 2.00, 18.00, 3, 2),
('Delivery', 25.00, 'DescuentoFrecuente', 5.00, 20.00, 4, 4);
select*from orden;

-- tabla detalle orden 
CREATE TABLE detalle_orden (
    id_detalle INT AUTO_INCREMENT PRIMARY KEY,
    cantidad INT NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    notas_preparacion VARCHAR(200),
    id_orden INT NOT NULL,
    idPlatillo INT NOT NULL,
    FOREIGN KEY (id_orden) REFERENCES orden(id_orden) ON DELETE CASCADE,
    FOREIGN KEY (idPlatillo) REFERENCES platillo(idPlatillo)
);

INSERT INTO detalle_orden (cantidad, subtotal, notas_preparacion, id_orden, idPlatillo)
VALUES
(2, 17.00, 'Sin cebolla', 1, 1),	
(1, 6.00, NULL, 2, 2),
(2, 11.00, 'Extra queso', 3, 7);


CREATE TABLE mesa(
id_mesa int auto_increment primary key,
numero_mesa int not null,
capacidad varchar(20) not null  
);

INSERT INTO mesa (numero_mesa, capacidad)
VALUES
(1, '2 personas'),
(2, '4 personas'),
(3, '6 personas');

-- ontener mesa en vez de slect*from;
DELIMITER //
CREATE PROCEDURE sp_ObtenerMesas()
BEGIN
    SELECT id_mesa,	numero_mesa, capacidad
    FROM mesa;
END //
DELIMITER ;
select*from mesa;

select*from platillo;
















SELECT 
    o.id_orden, o.estado, o.total, m.numero_mesa,
    e.nombre AS mesero, p.nombre AS platillo,
    d.cantidad, d.subtotal, d.notas_preparacion
FROM orden o
JOIN mesa m ON o.id_mesa = m.id_mesa
JOIN empleado e ON o.idEmpleado = e.idEmpleado
JOIN detalle_orden d ON o.id_orden = d.id_orden
JOIN platillo p ON d.idPlatillo = p.idPlatillo;


select*from producto;
alter table producto add column cantidad int default 0;