-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Jan 11, 2026 at 06:25 AM
-- Server version: 8.0.30
-- PHP Version: 8.5.1

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_jkt48`
--
CREATE DATABASE IF NOT EXISTS `db_jkt48` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE `db_jkt48`;

-- --------------------------------------------------------

--
-- Table structure for table `anggota`
--

CREATE TABLE `anggota` (
  `kdAngg` int NOT NULL,
  `nama` varchar(100) NOT NULL,
  `oshimen` varchar(100) NOT NULL,
  `jnsKelamin` varchar(20) NOT NULL,
  `tglLahir` date NOT NULL,
  `alamat` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `telp` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `anggota`
--

INSERT INTO `anggota` (`kdAngg`, `nama`, `oshimen`, `jnsKelamin`, `tglLahir`, `alamat`, `telp`) VALUES
(1, 'Andreas', 'JKT48: Fiony Alveria', 'Pria', '2005-05-04', 'Jl. Jenderal Sudirman, Gelora, Kecamatan Tanah Abang, Kota Jakarta Pusat, Daerah Khusus Ibukota Jakarta 10270', '082112034321'),
(2, 'Kendy Yohanes', 'JKT48: Cynthia Yaputera', 'Pria', '2006-10-12', 'Palem Ganda Asri 1, Gg. H. Lembang No.60, RT.002/RW.001, Karang Tengah, Kec. Karang Tengah, Kota Tangerang, Banten 15157', '081234567899'),
(3, 'Erika Richardo', 'JKT48: Freya Jayawardana', 'Wanita', '2004-12-14', 'Jalan BSD Raya Barat 1, Serpong, Pagedangan, Kabupaten Tangerang, Banten 15339', '083212435677'),
(4, 'Jehian Panangian Sijabat', 'Trainee: Catherina Vallencia', 'Pria', '1990-08-12', 'Ruko Goldfinch Blok SGD No. 3, Kabupaten Tangerang, Banten 15332', '089878674533'),
(5, 'Jacquelyn Chandra', 'JKT48: Angelina Christy', 'Wanita', '2000-02-28', 'Jl. BSD Grand Boulevard No.1, Pagedangan, Kec. Pagedangan, Kabupaten Tangerang, Banten 15339', '087766871234'),
(6, ' Shadira Firdausi', 'Trainee: Adeline Wijaya', 'Wanita', '1989-12-03', 'Jl. Jenderal Sudirman No.1, RT.001/RW.005, Babakan, Kec. Tangerang, Kota Tangerang, Banten 15118', '081122334355'),
(7, ' Raditya Dika', 'JKT48: Fritzy Rosmerian', 'Pria', '1981-03-09', 'Jl. Ciledug Raya, RT.10/RW.2, Petukangan Utara, Kec. Pesanggrahan, Kota Jakarta Selatan, Daerah Khusus Ibukota Jakarta 12260', '08776656463342'),
(8, ' Nadine Abigail', 'Trainee: Victoria Kimberly', 'Wanita', '2005-05-08', 'Jl. Letjen S. Parman No.Kav. 28, Tj. Duren Sel., Kec. Grogol petamburan, Kota Jakarta Barat, Daerah Khusus Ibukota Jakarta 11470', '08778867675546'),
(9, 'Raymond Surya Chin', 'JKT48: Fiony Alveria', 'Pria', '1999-09-17', 'Alam Sutera, Jalur Sutera Blvd No.45, Kunciran, Kec. Pinang, Kota Tangerang, Banten 15320', '081122334487'),
(10, 'Windah Basudara', 'JKT48: Freya Jayawardana', 'Pria', '1990-07-25', 'Jl. MH Thamrin No.1, Menteng, Kec. Menteng, Kota Jakarta Pusat, Daerah Khusus Ibukota Jakarta 10310', '087712345321');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
