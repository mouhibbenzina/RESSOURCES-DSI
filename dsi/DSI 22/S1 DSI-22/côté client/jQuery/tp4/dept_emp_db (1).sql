-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : dim. 13 nov. 2022 à 13:23
-- Version du serveur : 10.4.24-MariaDB
-- Version de PHP : 7.4.29

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `dept_emp_db`
--

-- --------------------------------------------------------

--
-- Structure de la table `departement`
--

CREATE TABLE `departement` (
  `idDepartement` varchar(3) NOT NULL,
  `designDepartement` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Déchargement des données de la table `departement`
--

INSERT INTO `departement` (`idDepartement`, `designDepartement`) VALUES
('s01', 'Fabrication'),
('s02', 'Emballage'),
('s03', 'Commercial'),
('s04', 'Administration'),
('s05', 'Fabriques');

-- --------------------------------------------------------

--
-- Structure de la table `employe`
--

CREATE TABLE `employe` (
  `matricule` varchar(4) NOT NULL,
  `idDepartement` varchar(3) DEFAULT NULL,
  `nom` varchar(25) NOT NULL,
  `prenom` varchar(20) NOT NULL,
  `cadre` char(1) NOT NULL DEFAULT 'N',
  `cin` varchar(8) NOT NULL,
  `tel` varchar(20) DEFAULT NULL,
  `email` varchar(50) NOT NULL,
  `motDePasse` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Déchargement des données de la table `employe`
--

INSERT INTO `employe` (`matricule`, `idDepartement`, `nom`, `prenom`, `cadre`, `cin`, `tel`, `email`, `motDePasse`) VALUES
('e001', 's01', 'Gheraba', 'Ibtihel', 'O', '11111111', '+21698111111', '', ''),
('e002', 's01', 'Juini', 'Adem', 'O', '22222222', '+21698222222', '', ''),
('e003', 's01', 'Mansouri', 'Islem', 'N', '33333333', '+21698333333', '', ''),
('e004', 's01', 'Saidana', 'Bilel', 'N', '44444444', '+21698444444', '', ''),
('e005', 's02', 'Berzig', 'Radouane', 'N', '55555555', '+21698555555', '', ''),
('e006', 's02', 'Aloui', 'Slim', 'N', '66666666', '+21698666666', '', ''),
('e007', 's02', 'Khesibi', 'Samar', 'O', '77777777', NULL, '', ''),
('e008', 's03', 'Jelassi', 'Siwar', 'O', '88888888', '+21698888888', '', ''),
('e009', 's03', 'Ben Ali', 'Firas', 'N', '99999999', '+21698999999', '', ''),
('e010', 's04', 'Trad', 'Mariem', 'N', '10101010', '+21698101010', '', ''),
('e011', 's04', 'Yahmadi', 'Malek', 'O', '12345678', NULL, '', ''),
('e013', 's04', 'GHAZOUANI', 'Ramzi', 'O', '12344321', '+21698123321', 'ghazouaniramzi@gmail.com', 'abcdefgh'),
('e014', 's01', 'Ali', 'Ali', 'O', '11111111', '+21698123321', '', '');

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `departement`
--
ALTER TABLE `departement`
  ADD PRIMARY KEY (`idDepartement`);

--
-- Index pour la table `employe`
--
ALTER TABLE `employe`
  ADD PRIMARY KEY (`matricule`),
  ADD KEY `AK_cin` (`cin`),
  ADD KEY `FK_EMPLOYE_APP01_DEPARTEMENT` (`idDepartement`);

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `employe`
--
ALTER TABLE `employe`
  ADD CONSTRAINT `FK_EMPLOYE_APP01_DEPARTEMENT` FOREIGN KEY (`idDepartement`) REFERENCES `departement` (`idDepartement`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
