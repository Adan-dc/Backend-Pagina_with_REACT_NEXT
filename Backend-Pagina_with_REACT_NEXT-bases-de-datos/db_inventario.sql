-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: localhost
-- Tiempo de generación: 02-12-2026 a las 06:57:21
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
-- Base de datos: `db_inventario`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `descuento_stock`
--

CREATE TABLE `descuento_stock` (
  `id` bigint(20) NOT NULL,
  `cantidad` int(11) DEFAULT NULL,
  `orden_id` bigint(20) DEFAULT NULL,
  `producto_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `descuento_stock`
--

INSERT INTO `descuento_stock` (`id`, `cantidad`, `orden_id`, `producto_id`) VALUES
(1, 1, 2, 1),
(2, 1, 2, 2),
(3, 1, 2, 3),
(4, 1, 3, 1),
(5, 1, 3, 2),
(6, 1, 3, 3),
(7, 3, 4, 100);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `inventario`
--

CREATE TABLE `inventario` (
  `id` bigint(20) NOT NULL,
  `producto_id` bigint(20) NOT NULL,
  `stock_critico` int(11) DEFAULT NULL,
  `stock_disponible` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `inventario`
--

INSERT INTO `inventario` (`id`, `producto_id`, `stock_critico`, `stock_disponible`) VALUES
(1, 1, 5, 18),
(2, 2, 5, 18),
(3, 3, 5, 18),
(4, 4, 5, 20),
(5, 5, 5, 20),
(6, 6, 5, 20),
(7, 7, 5, 20),
(8, 8, 5, 20),
(9, 9, 5, 20),
(10, 10, 5, 20),
(11, 11, 5, 20),
(12, 12, 5, 20),
(13, 13, 5, 20),
(14, 14, 5, 20),
(15, 15, 5, 20),
(16, 16, 5, 20),
(17, 17, 5, 20),
(18, 18, 5, 20),
(19, 19, 5, 20),
(20, 20, 5, 20),
(21, 21, 5, 20),
(22, 22, 5, 20),
(23, 23, 5, 20),
(24, 24, 5, 20),
(25, 25, 5, 20),
(26, 26, 5, 20),
(27, 27, 5, 20),
(28, 28, 5, 20),
(29, 29, 5, 20),
(30, 30, 5, 20),
(31, 31, 5, 20),
(32, 32, 5, 20),
(33, 33, 5, 20),
(34, 34, 5, 20),
(35, 35, 5, 20),
(36, 36, 5, 20),
(37, 37, 5, 20),
(38, 38, 5, 20),
(39, 39, 5, 20),
(40, 40, 5, 20),
(41, 41, 5, 20),
(42, 42, 5, 20),
(43, 43, 5, 20),
(44, 44, 5, 20),
(45, 45, 5, 20),
(46, 46, 5, 20),
(47, 47, 5, 20),
(48, 48, 5, 20),
(49, 49, 5, 20),
(50, 50, 5, 20),
(51, 51, 5, 20),
(52, 52, 5, 20),
(53, 53, 5, 20),
(54, 54, 5, 20),
(55, 55, 5, 20),
(56, 56, 5, 20),
(57, 57, 5, 20),
(58, 58, 5, 20),
(59, 59, 5, 20),
(60, 60, 5, 20),
(61, 61, 5, 20),
(62, 62, 5, 20),
(63, 63, 5, 20),
(64, 64, 5, 20),
(65, 65, 5, 20),
(66, 66, 5, 20),
(67, 67, 5, 20),
(68, 68, 5, 20),
(69, 69, 5, 20),
(70, 70, 5, 20),
(71, 71, 5, 20),
(72, 72, 5, 20),
(73, 73, 5, 20),
(74, 74, 5, 20),
(75, 75, 5, 20),
(76, 76, 5, 20),
(77, 77, 5, 20),
(78, 78, 5, 20),
(79, 79, 5, 20),
(80, 80, 5, 20),
(81, 81, 5, 20),
(82, 82, 5, 20),
(83, 83, 5, 20),
(84, 84, 5, 20),
(85, 85, 5, 20),
(86, 86, 5, 20),
(87, 87, 5, 20),
(88, 88, 5, 20),
(89, 89, 5, 20),
(90, 90, 5, 20),
(91, 91, 5, 20),
(92, 92, 5, 20),
(93, 93, 5, 20),
(94, 94, 5, 20),
(95, 95, 5, 20),
(96, 96, 5, 20),
(97, 97, 5, 20),
(98, 98, 5, 20),
(99, 99, 5, 20),
(100, 100, 2, 2);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `descuento_stock`
--
ALTER TABLE `descuento_stock`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKg7b1cimgmlxqwn019lq16ilak` (`orden_id`,`producto_id`);

--
-- Indices de la tabla `inventario`
--
ALTER TABLE `inventario`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKk6s7p1vvfeqoq5lc5f61ndoam` (`producto_id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `descuento_stock`
--
ALTER TABLE `descuento_stock`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de la tabla `inventario`
--
ALTER TABLE `inventario`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=101;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
