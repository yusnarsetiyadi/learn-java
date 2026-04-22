-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3307
-- Generation Time: Jun 26, 2025 at 07:37 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `dbaplikasipenyewaanmobil`
--

-- --------------------------------------------------------

--
-- Table structure for table `tbcustomer`
--

CREATE TABLE `tbcustomer` (
  `tlp` varchar(255) NOT NULL,
  `nama` varchar(255) NOT NULL,
  `jk` varchar(255) NOT NULL,
  `kota` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `tbcustomer`
--

INSERT INTO `tbcustomer` (`tlp`, `nama`, `jk`, `kota`, `password`) VALUES
('085715462196', 'Dede Aldian Firmansyah', 'L', 'Bogor', '25d55ad283aa400af464c76d713c07ad'),
('085715462197', 'Andi', 'L', 'Depok', '25d55ad283aa400af464c76d713c07ad'),
('085715462198', 'Budi', 'L', 'Jakarta', '25d55ad283aa400af464c76d713c07ad');

-- --------------------------------------------------------

--
-- Table structure for table `tbmobil`
--

CREATE TABLE `tbmobil` (
  `kodemobil` varchar(255) NOT NULL,
  `namamobil` varchar(255) NOT NULL,
  `tipemobil` varchar(255) NOT NULL,
  `hargasewa` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `tbmobil`
--

INSERT INTO `tbmobil` (`kodemobil`, `namamobil`, `tipemobil`, `hargasewa`) VALUES
('M01', 'Honda Civic', 'Sedan', 10000000),
('M02', 'Pajero Sport', 'Crossover', 5000000),
('M03', 'BYD Seal', 'Hatchback', 3000000);

-- --------------------------------------------------------

--
-- Table structure for table `tbsewa`
--

CREATE TABLE `tbsewa` (
  `tlp` varchar(255) NOT NULL,
  `kodemobil` varchar(255) NOT NULL,
  `tglmulai` varchar(255) NOT NULL,
  `tglselesai` varchar(255) NOT NULL,
  `totalbiaya` int(11) NOT NULL,
  `status` varchar(255) NOT NULL,
  `gambar` varchar(255) NOT NULL DEFAULT '',
  `ulasan` varchar(255) NOT NULL DEFAULT ''
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Dumping data for table `tbsewa`
--

INSERT INTO `tbsewa` (`tlp`, `kodemobil`, `tglmulai`, `tglselesai`, `totalbiaya`, `status`, `gambar`, `ulasan`) VALUES
('085715462196', 'M01', '2025-06-26', '2025-06-27', 10000000, 'Return', 'Acer_Wallpaper_01_5000x2814.jpg', 'mantap mobil nya'),
('085715462196', 'M01', '2025-07-01', '2025-07-05', 40000000, 'Return', 'Acer_Wallpaper_01_5000x2814.jpg', 'mantap mobil nya'),
('085715462197', 'M02', '2025-06-29', '2025-06-30', 5000000, 'Rent', '', ''),
('085715462198', 'M03', '2025-07-10', '2025-07-12', 6000000, 'Rent', '', ''),
('085715462196', 'M03', '2025-07-10', '2025-07-12', 6000000, 'Return', 'Planet9_Wallpaper_5000x2813.jpg', 'mobil nya keren'),
('085715462197', 'M01', '2025-07-03', '2025-07-05', 20000000, 'Rent', '', '');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `tbcustomer`
--
ALTER TABLE `tbcustomer`
  ADD PRIMARY KEY (`tlp`);

--
-- Indexes for table `tbmobil`
--
ALTER TABLE `tbmobil`
  ADD PRIMARY KEY (`kodemobil`);

--
-- Indexes for table `tbsewa`
--
ALTER TABLE `tbsewa`
  ADD KEY `fk_tbsewa_tbcustomer` (`tlp`),
  ADD KEY `fk_tbsewa_tbmobil` (`kodemobil`);

--
-- Constraints for dumped tables
--

--
-- Constraints for table `tbsewa`
--
ALTER TABLE `tbsewa`
  ADD CONSTRAINT `fk_tbsewa_tbcustomer` FOREIGN KEY (`tlp`) REFERENCES `tbcustomer` (`tlp`),
  ADD CONSTRAINT `fk_tbsewa_tbmobil` FOREIGN KEY (`kodemobil`) REFERENCES `tbmobil` (`kodemobil`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
