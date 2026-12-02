-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: localhost
-- Tiempo de generación: 02-12-2026 a las 06:57:27
-- Versión del servidor: 10.11.19-MariaDB
-- Versión de PHP: 8.3.37

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `db_ordenes`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `detalle_orden`
--

CREATE TABLE `detalle_orden` (
  `id` bigint(20) NOT NULL,
  `cantidad` int(11) NOT NULL,
  `nombre_producto` varchar(255) DEFAULT NULL,
  `precio` int(11) NOT NULL,
  `producto_id` bigint(20) DEFAULT NULL,
  `orden_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `detalle_orden`
--

INSERT INTO `detalle_orden` (`id`, `cantidad`, `nombre_producto`, `precio`, `producto_id`, `orden_id`) VALUES
(1, 2, 'six pack cerveza becker lata 473 cc', 4500, 4, 1),
(2, 1, 'six pack cerveza escudo silver lata 473 cc', 4050, 1, 2),
(3, 1, 'six pack cerveza escudo lata 473 cc', 4500, 2, 2),
(4, 1, 'six pack cerveza cristal lata 473 cc', 4500, 3, 2),
(5, 1, 'six pack cerveza escudo silver lata 473 cc', 4050, 1, 3),
(6, 1, 'six pack cerveza escudo lata 473 cc', 4500, 2, 3),
(7, 1, 'six pack cerveza cristal lata 473 cc', 4500, 3, 3),
(8, 3, 'TESST', 1000, 100, 4);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `orden`
--

CREATE TABLE `orden` (
  `id` bigint(20) NOT NULL,
  `calle` varchar(255) DEFAULT NULL,
  `cliente_id` bigint(20) DEFAULT NULL,
  `codigo` varchar(255) DEFAULT NULL,
  `comuna` varchar(255) DEFAULT NULL,
  `departamento` varchar(255) DEFAULT NULL,
  `fecha` date DEFAULT NULL,
  `indicaciones` varchar(255) DEFAULT NULL,
  `region` varchar(255) DEFAULT NULL,
  `total` int(11) DEFAULT NULL,
  `apellidos_cliente` varchar(255) DEFAULT NULL,
  `correo_cliente` varchar(255) DEFAULT NULL,
  `nombre_cliente` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `orden`
--

INSERT INTO `orden` (`id`, `calle`, `cliente_id`, `codigo`, `comuna`, `departamento`, `fecha`, `indicaciones`, `region`, `total`, `apellidos_cliente`, `correo_cliente`, `nombre_cliente`) VALUES
(1, 'Av. Eduardo Kastenia', 11, 'ORD-001', 'providencia', '', '2026-12-01', 'Dejar al frente de la reja', 'ohiggins', 9000, NULL, NULL, NULL),
(2, 'Av. Tercera transversal', 1, 'ORD-002', 'santiago', '3940', '2026-12-02', '', 'metropolitana', 13050, NULL, NULL, NULL),
(3, 'Av. Eduardo Kastenia', 1, 'ORD-003', 'santiago', '3940', '2026-12-02', '', 'metropolitana', 13050, 'Gonzalez', 'gabri.gonzalezn@duocuc.cl', 'Gabriel'),
(4, 'Av. Eduardo Kastenia', 1, 'ORD-004', 'santiago', '3940', '2026-12-02', '', 'metropolitana', 3000, 'Gonzalez', 'gabri.gonzalezn@duocuc.cl', 'Gabriel');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `detalle_orden`
--
ALTER TABLE `detalle_orden`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKqdjy4ifpng402x0bnpx9etujp` (`orden_id`);

--
-- Indices de la tabla `orden`
--
ALTER TABLE `orden`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `detalle_orden`
--
ALTER TABLE `detalle_orden`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT de la tabla `orden`
--
ALTER TABLE `orden`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `detalle_orden`
--
ALTER TABLE `detalle_orden`
  ADD CONSTRAINT `FKqdjy4ifpng402x0bnpx9etujp` FOREIGN KEY (`orden_id`) REFERENCES `orden` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
