-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Jan 12, 2026 at 10:04 AM
-- Server version: 8.0.30
-- PHP Version: 8.1.10

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `perikanan`
--

-- --------------------------------------------------------

--
-- Table structure for table `alat`
--

CREATE TABLE `alat` (
  `id_alat` int NOT NULL,
  `type_alat` varchar(50) DEFAULT NULL,
  `nama_alat` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `alat`
--

INSERT INTO `alat` (`id_alat`, `type_alat`, `nama_alat`) VALUES
(1, 'Jaring', 'Jaring Insang'),
(2, 'Pancing', 'Pancing Ulur'),
(3, 'Bubu', 'Perangkap Ikan'),
(4, 'Jala', 'Jala Lempar');

-- --------------------------------------------------------

--
-- Table structure for table `ikan`
--

CREATE TABLE `ikan` (
  `id_ikan` int NOT NULL,
  `jenis` varchar(50) DEFAULT NULL,
  `nama_ikan` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `ikan`
--

INSERT INTO `ikan` (`id_ikan`, `jenis`, `nama_ikan`) VALUES
(1, 'Laut', 'Tuna'),
(2, 'Laut', 'Tongkol'),
(3, 'Laut', 'Cakalang'),
(7, 'Laut', 'Tenggiri'),
(8, 'Laut', 'Kerapu');

-- --------------------------------------------------------

--
-- Table structure for table `kapal`
--

CREATE TABLE `kapal` (
  `id_kapal` int NOT NULL,
  `type_kapal` varchar(50) DEFAULT NULL,
  `sub_kapal` varchar(50) DEFAULT NULL,
  `ukuran_kapal` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `kapal`
--

INSERT INTO `kapal` (`id_kapal`, `type_kapal`, `sub_kapal`, `ukuran_kapal`) VALUES
(1, 'Kapal Motor', 'Kapal Pancing', '10-30 GT'),
(2, 'Kapal Motor', 'Kapal Jaring', '5-20 GT'),
(3, 'Kapal Motor', 'Kapal Bubu', '3-10 GT'),
(4, 'Kapal Motor', 'Kapal Rawai', '10-30 GT'),
(5, 'Kapal Motor', 'Kapal Pancing', '5-20 GT'),
(6, 'Kapal Motor', 'Kapal Jaring Dasar', '3-10 GT');

-- --------------------------------------------------------

--
-- Table structure for table `nelayan`
--

CREATE TABLE `nelayan` (
  `id_nelayan` int NOT NULL,
  `nama_nelayan` varchar(50) NOT NULL,
  `umur` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `nelayan`
--

INSERT INTO `nelayan` (`id_nelayan`, `nama_nelayan`, `umur`) VALUES
(1, 'Budi Santoso', '40'),
(2, 'Andi Pratama', '35'),
(3, 'Joko Mulyono', '45'),
(4, 'Slamet Riyadi', '50'),
(5, 'Rizal Hidayat', '50');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id_user` int NOT NULL,
  `username` varchar(20) NOT NULL,
  `password` varchar(255) NOT NULL,
  `level` enum('Admin','Nelayan') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id_user`, `username`, `password`, `level`) VALUES
(1, 'PramEinstein', 'eins444', 'Admin'),
(2, 'JungAhyeon', 'yeon777\r\n', 'Admin'),
(3, 'BudiSantoso', 'Budi0101\r\n', 'Nelayan'),
(4, 'AndiPratama', 'andi222', 'Nelayan'),
(5, 'JokoMulyono', 'joko001', 'Nelayan'),
(6, 'SlametRiyadi', 'yadi123', 'Nelayan'),
(7, 'RizalHidayat', 'rizal070', 'Nelayan');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `alat`
--
ALTER TABLE `alat`
  ADD PRIMARY KEY (`id_alat`);

--
-- Indexes for table `ikan`
--
ALTER TABLE `ikan`
  ADD PRIMARY KEY (`id_ikan`);

--
-- Indexes for table `kapal`
--
ALTER TABLE `kapal`
  ADD PRIMARY KEY (`id_kapal`);

--
-- Indexes for table `nelayan`
--
ALTER TABLE `nelayan`
  ADD PRIMARY KEY (`id_nelayan`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id_user`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `alat`
--
ALTER TABLE `alat`
  MODIFY `id_alat` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `ikan`
--
ALTER TABLE `ikan`
  MODIFY `id_ikan` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `kapal`
--
ALTER TABLE `kapal`
  MODIFY `id_kapal` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `nelayan`
--
ALTER TABLE `nelayan`
  MODIFY `id_nelayan` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id_user` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
