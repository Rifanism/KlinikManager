-- phpMyAdmin SQL Dump
-- version 5.2.2
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Dec 09, 2025 at 06:48 AM
-- Server version: 8.4.3
-- PHP Version: 8.3.26

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `klinikmanager`
--

-- --------------------------------------------------------

--
-- Table structure for table `dokter`
--

CREATE TABLE `dokter` (
  `id` int NOT NULL,
  `spesialis` varchar(50) DEFAULT NULL,
  `nomor_izin` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `dokter`
--

INSERT INTO `dokter` (`id`, `spesialis`, `nomor_izin`) VALUES
(2, 'Anak', 'IZN-001-2025'),
(3, 'Umum', 'IZN-002-2025'),
(4, 'Saraf', 'IZN-003-2025'),
(9, 'Gigi', 'IZN-004-2025'),
(10, 'Kulit & Kelamin', 'IZN-005-2025'),
(11, 'Kandungan', 'IZN-006-2025'),
(12, 'Bedah Umum', 'IZN-007-2025');

-- --------------------------------------------------------

--
-- Table structure for table `jadwal_dokter`
--

CREATE TABLE `jadwal_dokter` (
  `id` int NOT NULL,
  `dokter_id` int NOT NULL,
  `hari` enum('Senin','Selasa','Rabu','Kamis','Jumat','Sabtu','Minggu') NOT NULL,
  `jam_mulai` time NOT NULL,
  `jam_selesai` time NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `jadwal_dokter`
--

INSERT INTO `jadwal_dokter` (`id`, `dokter_id`, `hari`, `jam_mulai`, `jam_selesai`) VALUES
(1, 2, 'Senin', '08:00:00', '14:00:00'),
(2, 2, 'Rabu', '08:00:00', '12:00:00'),
(3, 3, 'Senin', '08:00:00', '12:00:00'),
(4, 3, 'Kamis', '13:00:00', '17:00:00'),
(5, 3, 'Sabtu', '09:00:00', '12:00:00'),
(6, 4, 'Selasa', '10:00:00', '14:00:00'),
(7, 4, 'Jumat', '09:00:00', '12:00:00'),
(8, 4, 'Minggu', '08:00:00', '11:00:00'),
(9, 2, 'Selasa', '09:00:00', '13:00:00'),
(10, 2, 'Jumat', '10:00:00', '15:00:00'),
(11, 3, 'Selasa', '15:00:00', '18:00:00'),
(12, 4, 'Kamis', '08:00:00', '11:00:00'),
(13, 9, 'Senin', '09:00:00', '12:00:00'),
(14, 9, 'Kamis', '14:00:00', '18:00:00'),
(15, 9, 'Sabtu', '08:00:00', '11:00:00'),
(16, 10, 'Selasa', '10:00:00', '14:00:00'),
(17, 10, 'Jumat', '16:00:00', '20:00:00'),
(18, 11, 'Senin', '13:00:00', '17:00:00'),
(19, 11, 'Rabu', '08:00:00', '12:00:00'),
(20, 11, 'Sabtu', '10:00:00', '14:00:00'),
(21, 12, 'Selasa', '08:00:00', '12:00:00'),
(22, 12, 'Kamis', '14:00:00', '18:00:00'),
(23, 12, 'Minggu', '09:00:00', '12:00:00');

-- --------------------------------------------------------

--
-- Table structure for table `kunjungan`
--

CREATE TABLE `kunjungan` (
  `id` int NOT NULL,
  `pasien_id` int NOT NULL,
  `dokter_id` int NOT NULL,
  `tanggal` date NOT NULL,
  `jam` time NOT NULL,
  `keluhan` text,
  `diagnosis` text,
  `obat` text,
  `status` enum('Jadwal','Selesai','Batal') DEFAULT 'Jadwal',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `kunjungan`
--

INSERT INTO `kunjungan` (`id`, `pasien_id`, `dokter_id`, `tanggal`, `jam`, `keluhan`, `diagnosis`, `obat`, `status`, `created_at`) VALUES
(1, 5, 2, '2025-12-02', '10:00:00', 'Pusing & mual', 'Vertigo', 'Paracetamol', 'Jadwal', '2025-12-01 08:00:00'),
(2, 6, 3, '2025-12-03', '09:00:00', 'Demam dan batuk', 'ISPA Ringan', 'Paracetamol', 'Selesai', '2025-12-01 08:10:00'),
(3, 6, 4, '2025-12-05', '11:00:00', 'Kesemutan', NULL, NULL, 'Jadwal', '2025-12-01 08:20:00'),
(4, 7, 3, '2025-12-04', '08:30:00', 'Flu', NULL, NULL, 'Batal', '2025-12-01 08:30:00'),
(5, 8, 4, '2025-12-06', '13:30:00', 'Migrain', NULL, NULL, 'Jadwal', '2025-12-01 08:40:00'),
(6, 13, 2, '2025-12-07', '09:30:00', 'Sakit gigi', 'Karies', 'Ibuprofen', 'Selesai', '2025-12-02 09:00:00'),
(7, 14, 10, '2025-12-07', '11:00:00', 'Ruam merah', 'Dermatitis kontak', 'Salep hidrokortison', 'Selesai', '2025-12-02 09:05:00'),
(8, 15, 3, '2025-12-08', '10:00:00', 'Demam tinggi', 'Demam dengue', 'Perawatan lanjutan', 'Jadwal', '2025-12-02 09:10:00'),
(9, 16, 12, '2025-12-09', '14:00:00', 'Sakit perut hebat', 'Apendisitis', 'Obat pra-op', 'Jadwal', '2025-12-02 09:15:00'),
(10, 17, 11, '2025-12-09', '08:00:00', 'Konsultasi kehamilan', 'Trimester 2 check', 'Vitamin prenatal', 'Selesai', '2025-12-02 09:20:00'),
(11, 18, 2, '2025-12-10', '15:00:00', 'Check up tahunan', 'Sehat', 'Vitamin C', 'Selesai', '2025-12-02 09:25:00'),
(12, 19, 9, '2025-12-11', '09:00:00', 'Gusi bengkak', 'Gingivitis', 'Mouthwash', 'Jadwal', '2025-12-02 09:30:00'),
(13, 20, 4, '2025-12-11', '11:30:00', 'Sakit kepala', 'Migrain kronis', 'Sumatriptan', 'Jadwal', '2025-12-02 09:35:00'),
(14, 21, 10, '2025-12-12', '16:00:00', 'Kulit gatal', 'Alergi kontak', 'Antihistamin', 'Selesai', '2025-12-02 09:40:00'),
(15, 22, 3, '2025-12-12', '08:30:00', 'Demam', 'Flu', 'Paracetamol', 'Jadwal', '2025-12-02 09:45:00'),
(16, 23, 12, '2025-12-13', '10:30:00', 'Lutut sakit', 'Cedera ringan', 'Painkiller', 'Jadwal', '2025-12-02 09:50:00'),
(17, 5, 9, '2025-12-14', '13:00:00', 'Scaling', 'Plak tebal', 'Obat kumur', 'Jadwal', '2025-12-02 09:55:00'),
(18, 6, 2, '2025-12-14', '09:15:00', 'Kontrol demam', 'Pemulihan', 'Paracetamol', 'Selesai', '2025-12-02 10:00:00'),
(19, 7, 11, '2025-12-15', '07:45:00', 'Nyeri perut', 'Gastritis', 'Antasida', 'Selesai', '2025-12-02 10:05:00'),
(20, 8, 4, '2025-12-15', '12:00:00', 'Kesemutan kaki', 'Neuropati ringan', 'Vitamin B kompleks', 'Jadwal', '2025-12-02 10:10:00'),
(21, 15, 10, '2025-12-16', '17:00:00', 'Kulit kering', 'Xerosis', 'Moisturizer', 'Jadwal', '2025-12-02 10:15:00'),
(22, 16, 3, '2025-12-17', '10:45:00', 'Batuk lama', 'Bronkitis ringan', 'Antibiotik', 'Jadwal', '2025-12-02 10:20:00'),
(23, 17, 2, '2025-12-18', '11:15:00', 'Periksa rutin', 'Sehat', 'Vitamin harian', 'Selesai', '2025-12-02 10:25:00'),
(24, 18, 9, '2025-12-19', '15:30:00', 'Tambal gigi', 'Karies', 'Tambal resin', 'Batal', '2025-12-02 10:30:00'),
(25, 19, 12, '2025-12-20', '09:00:00', 'Kontrol pasca operasi', 'Pemulihan baik', 'Pain management', 'Jadwal', '2025-12-02 10:35:00');

-- --------------------------------------------------------

--
-- Table structure for table `pasien`
--

CREATE TABLE `pasien` (
  `id` int NOT NULL,
  `tanggal_lahir` date DEFAULT NULL,
  `alamat` varchar(50) DEFAULT NULL,
  `gender` enum('L','P') DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `pasien`
--

INSERT INTO `pasien` (`id`, `tanggal_lahir`, `alamat`, `gender`) VALUES
(5, '1999-04-02', 'Jakarta', 'L'),
(6, '1997-08-12', 'Bandung', 'P'),
(7, '2000-03-05', 'Surabaya', 'L'),
(8, '1998-02-11', 'Yogyakarta', 'L'),
(13, '1995-09-09', 'Semarang', 'P'),
(14, '1992-07-21', 'Bogor', 'L'),
(15, '1996-11-30', 'Medan', 'P'),
(16, '1989-12-12', 'Malang', 'L'),
(17, '1994-01-19', 'Padang', 'P'),
(18, '1988-05-23', 'Pontianak', 'L'),
(19, '1993-08-17', 'Denpasar', 'P'),
(20, '1990-02-08', 'Makassar', 'L'),
(21, '1997-06-14', 'Solo', 'P'),
(22, '1991-03-28', 'Palembang', 'L'),
(23, '1998-10-02', 'Manado', 'L'),
(24, '1987-07-07', 'Banda Aceh', 'P'),
(25, '1992-04-14', 'Balikpapan', 'L'),
(26, '1999-01-27', 'Banjarmasin', 'P'),
(27, '1995-05-05', 'Kupang', 'L'),
(28, '1986-11-18', 'Cirebon', 'P'),
(29, '1993-09-03', 'Tasikmalaya', 'L'),
(30, '1990-12-25', 'Mataram', 'P'),
(31, '1998-06-22', 'Serang', 'L'),
(32, '1985-02-14', 'Pekanbaru', 'P'),
(33, '1994-08-30', 'Cimahi', 'L'),
(34, '1991-10-19', 'Batam', 'P'),
(35, '1997-12-07', 'Samarinda', 'L'),
(36, '1989-03-11', 'Jayapura', 'P'),
(37, '1996-01-29', 'Cilegon', 'L'),
(38, '1988-09-15', 'Depok', 'P');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL,
  `name` varchar(50) NOT NULL,
  `email` varchar(20) DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `role` enum('Admin','Dokter','Pasien') NOT NULL DEFAULT 'Pasien',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `password`, `name`, `email`, `phone`, `role`, `created_at`) VALUES
(1, 'admin', 'admin123', 'Admin Sistem', 'admin@mail.com', '0811111111', 'Admin', '2025-11-29 15:04:01'),
(2, 'dokter01', 'dokter123', 'Dr. Anita Wijaya', 'anita@mail.com', '0822334455', 'Dokter', '2025-11-29 15:04:01'),
(3, 'dokter02', 'dokter123', 'Dr. Budi Santoso', 'budi@mail.com', '0833445566', 'Dokter', '2025-11-29 15:04:01'),
(4, 'dokter03', 'dokter123', 'Dr. Sinta Manurung', 'sinta@mail.com', '0822001122', 'Dokter', '2025-12-01 08:00:00'),
(5, 'pasien01', 'pasien123', 'Aldo Pratama', 'aldo@mail.com', '0812345678', 'Pasien', '2025-11-29 15:04:01'),
(6, 'pasien02', 'pasien123', 'Dewi Lestari', 'dewi@mail.com', '0898765432', 'Pasien', '2025-11-29 15:04:01'),
(7, 'pasien03', 'pasien123', 'Rian Saputra', 'rian@mail.com', '0877554433', 'Pasien', '2025-11-29 15:04:01'),
(8, 'pasien04', 'pasien123', 'Budi Mahendra', 'budi.mahen@mail.com', '0812000111', 'Pasien', '2025-12-01 08:00:00'),
(9, 'dokter04', 'dokter123', 'Dr. Citra Halim', 'citra@mail.com', '0813456789', 'Dokter', '2025-12-05 07:30:00'),
(10, 'dokter05', 'dokter123', 'Dr. Fajar Rahman', 'fajar@mail.com', '0821456789', 'Dokter', '2025-12-05 07:32:00'),
(11, 'dokter06', 'dokter123', 'Dr. Lala Kusuma', 'lala@mail.com', '0832456789', 'Dokter', '2025-12-05 07:35:00'),
(12, 'dokter07', 'dokter123', 'Dr. Yoga Prasetyo', 'yoga@mail.com', '0853456789', 'Dokter', '2025-12-05 07:40:00'),
(13, 'pasien05', 'pasien123', 'Siti Rahma', 'siti@mail.com', '0813459900', 'Pasien', '2025-12-02 10:00:00'),
(14, 'pasien06', 'pasien123', 'Yohan Setiawan', 'yohan@mail.com', '0812783344', 'Pasien', '2025-12-02 10:05:00'),
(15, 'pasien07', 'pasien123', 'Mega Lestari', 'mega@mail.com', '0822781122', 'Pasien', '2025-12-02 10:10:00'),
(16, 'pasien08', 'pasien123', 'Rudi Hartono', 'rudi@mail.com', '0821998877', 'Pasien', '2025-12-02 10:15:00'),
(17, 'pasien09', 'pasien123', 'Nina Wulandari', 'nina@mail.com', '0832883344', 'Pasien', '2025-12-02 10:20:00'),
(18, 'pasien10', 'pasien123', 'Teguh Saputra', 'teguh@mail.com', '0832110099', 'Pasien', '2025-12-02 10:25:00'),
(19, 'pasien11', 'pasien123', 'Fina Maharani', 'fina@mail.com', '0852110099', 'Pasien', '2025-12-02 10:30:00'),
(20, 'pasien12', 'pasien123', 'Doni Prakoso', 'doni@mail.com', '0842221009', 'Pasien', '2025-12-02 10:35:00'),
(21, 'pasien13', 'pasien123', 'Karin Natalia', 'karin@mail.com', '0821988776', 'Pasien', '2025-12-02 10:40:00'),
(22, 'pasien14', 'pasien123', 'Andi Wijaya', 'andi.wijaya@mail.com', '0813555777', 'Pasien', '2025-12-02 10:45:00'),
(23, 'pasien15', 'pasien123', 'Lukas Adrian', 'lukas@mail.com', '0813111444', 'Pasien', '2025-12-02 10:50:00'),
(24, 'pasien16', 'pasien123', 'Dita Anjani', 'dita@mail.com', '0813000101', 'Pasien', '2025-12-02 10:55:00'),
(25, 'pasien17', 'pasien123', 'Rangga Putra', 'rangga@mail.com', '0813000102', 'Pasien', '2025-12-02 11:00:00'),
(26, 'pasien18', 'pasien123', 'Lina Oktaviani', 'lina.okt@mail.com', '0813000103', 'Pasien', '2025-12-02 11:05:00'),
(27, 'pasien19', 'pasien123', 'Agus Firmansyah', 'agus@mail.com', '0813000104', 'Pasien', '2025-12-02 11:10:00'),
(28, 'pasien20', 'pasien123', 'Maya Salsabila', 'maya@mail.com', '0813000105', 'Pasien', '2025-12-02 11:15:00'),
(29, 'pasien21', 'pasien123', 'Farhan Hidayat', 'farhan@mail.com', '0813000106', 'Pasien', '2025-12-02 11:20:00'),
(30, 'pasien22', 'pasien123', 'Nadya Permata', 'nadya@mail.com', '0813000107', 'Pasien', '2025-12-02 11:25:00'),
(31, 'pasien23', 'pasien123', 'Rico Alamsyah', 'rico@mail.com', '0813000108', 'Pasien', '2025-12-02 11:30:00'),
(32, 'pasien24', 'pasien123', 'Putri Amelia', 'putri@mail.com', '0813000109', 'Pasien', '2025-12-02 11:35:00'),
(33, 'pasien25', 'pasien123', 'Damar Pratama', 'damar@mail.com', '0813000110', 'Pasien', '2025-12-02 11:40:00'),
(34, 'pasien26', 'pasien123', 'Lusi Maharani', 'lusi@mail.com', '0813000111', 'Pasien', '2025-12-02 11:45:00'),
(35, 'pasien27', 'pasien123', 'Ilham Kurnia', 'ilham@mail.com', '0813000112', 'Pasien', '2025-12-02 11:50:00'),
(36, 'pasien28', 'pasien123', 'Siska Andri', 'siska@mail.com', '0813000113', 'Pasien', '2025-12-02 11:55:00'),
(37, 'pasien29', 'pasien123', 'Gilang Saputra', 'gilang@mail.com', '0813000114', 'Pasien', '2025-12-02 12:00:00'),
(38, 'pasien30', 'pasien123', 'Vina Kartika', 'vina@mail.com', '0813000115', 'Pasien', '2025-12-02 12:05:00');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `dokter`
--
ALTER TABLE `dokter`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `jadwal_dokter`
--
ALTER TABLE `jadwal_dokter`
  ADD PRIMARY KEY (`id`),
  ADD KEY `dokter_id` (`dokter_id`);

--
-- Indexes for table `kunjungan`
--
ALTER TABLE `kunjungan`
  ADD PRIMARY KEY (`id`),
  ADD KEY `pasien_id` (`pasien_id`),
  ADD KEY `dokter_id` (`dokter_id`);

--
-- Indexes for table `pasien`
--
ALTER TABLE `pasien`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `jadwal_dokter`
--
ALTER TABLE `jadwal_dokter`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=24;

--
-- AUTO_INCREMENT for table `kunjungan`
--
ALTER TABLE `kunjungan`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=26;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=39;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `dokter`
--
ALTER TABLE `dokter`
  ADD CONSTRAINT `dokter_ibfk_1` FOREIGN KEY (`id`) REFERENCES `users` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `jadwal_dokter`
--
ALTER TABLE `jadwal_dokter`
  ADD CONSTRAINT `jadwal_dokter_ibfk_1` FOREIGN KEY (`dokter_id`) REFERENCES `dokter` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `kunjungan`
--
ALTER TABLE `kunjungan`
  ADD CONSTRAINT `kunjungan_ibfk_1` FOREIGN KEY (`pasien_id`) REFERENCES `pasien` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `kunjungan_ibfk_2` FOREIGN KEY (`dokter_id`) REFERENCES `dokter` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `pasien`
--
ALTER TABLE `pasien`
  ADD CONSTRAINT `pasien_ibfk_1` FOREIGN KEY (`id`) REFERENCES `users` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
