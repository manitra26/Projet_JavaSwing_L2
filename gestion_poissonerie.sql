-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1:3306
-- Généré le : mer. 13 mai 2026 à 15:23
-- Version du serveur : 9.1.0
-- Version de PHP : 8.3.14

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `gestion_poissonerie`
--

-- --------------------------------------------------------

--
-- Structure de la table `clients`
--

DROP TABLE IF EXISTS `clients`;
CREATE TABLE IF NOT EXISTS `clients` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(50) NOT NULL,
  `telephone` varchar(13) NOT NULL,
  `adresse` text NOT NULL,
  `sexe` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Déchargement des données de la table `clients`
--

INSERT INTO `clients` (`id`, `nom`, `telephone`, `adresse`, `sexe`) VALUES
(1, 'RAKOTONIRAINY', '0326547893', 'AMBALAVATO', 'HOMME'),
(2, 'RANGITASOA', '0322314236', 'FIANARANTSOA', 'HOMME'),
(3, 'NIRIANTSOA RAZAKANDRAINY', '0326745620', 'TOLIARA', 'HOMME'),
(4, 'RAZAFIRA', '0384545612', 'ANTANANARIVO', 'HOMME'),
(5, 'MIRASOA SEHENO', '0347845623', 'TOAMASINA', 'HOMME'),
(6, 'MARIAH NAMBININTSOA', '0346061624', 'DIEGO', 'HOMME'),
(7, 'RAFELANA', '0346061626', 'MORONDAVA', 'HOMME'),
(8, 'MANUELLAH', '0326724373', 'MANAKARA', 'FEMME');

-- --------------------------------------------------------

--
-- Structure de la table `commandes`
--

DROP TABLE IF EXISTS `commandes`;
CREATE TABLE IF NOT EXISTS `commandes` (
  `id` int NOT NULL AUTO_INCREMENT,
  `date_commande` date NOT NULL,
  `client_id` int NOT NULL,
  `produit_id` int NOT NULL,
  `quantite` int NOT NULL,
  `prix_unitaire` decimal(10,2) NOT NULL,
  `total` decimal(10,2) DEFAULT NULL,
  `statut` varchar(20) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `client_id` (`client_id`),
  KEY `produit_id` (`produit_id`)
) ENGINE=MyISAM AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Déchargement des données de la table `commandes`
--

INSERT INTO `commandes` (`id`, `date_commande`, `client_id`, `produit_id`, `quantite`, `prix_unitaire`, `total`, `statut`) VALUES
(2, '2025-05-27', 1, 4, 3, 10000.00, 30000.00, 'En attente'),
(3, '2025-09-21', 1, 6, 1, 250000.00, 250000.00, 'en attente'),
(15, '2025-01-01', 7, 6, 1, 250000.00, 250000.00, 'en attente'),
(16, '2025-02-01', 7, 6, 2, 250000.00, 500000.00, 'en attente'),
(17, '2025-02-21', 1, 7, 1, 200000.00, 200000.00, 'en attente'),
(13, '2025-10-12', 8, 1, 1, 20000.00, 20000.00, 'en attente');

-- --------------------------------------------------------

--
-- Structure de la table `produits`
--

DROP TABLE IF EXISTS `produits`;
CREATE TABLE IF NOT EXISTS `produits` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) NOT NULL,
  `type_poisson` varchar(50) NOT NULL,
  `quantite` int NOT NULL,
  `unite_mesure` enum('kg','pièce') DEFAULT 'kg',
  `prix_unitaire` decimal(10,2) NOT NULL,
  `date_arrivee` date NOT NULL,
  `date_peremption` date NOT NULL,
  `fournisseur` varchar(100) DEFAULT NULL,
  `statut` enum('frais','congelé','surgelé') DEFAULT 'frais',
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Déchargement des données de la table `produits`
--

INSERT INTO `produits` (`id`, `nom`, `type_poisson`, `quantite`, `unite_mesure`, `prix_unitaire`, `date_arrivee`, `date_peremption`, `fournisseur`, `statut`) VALUES
(1, 'Tylapia', 'Poissons osseux', 0, '', 20000.00, '2025-01-12', '2025-04-15', 'RAKOTO', 'frais'),
(4, 'Thon', 'Requin', 1, '', 10000.00, '2022-12-12', '2025-12-12', 'RASOA', 'frais'),
(6, 'Carpe', 'Poissons de mer', 1, '', 250000.00, '2025-01-14', '2025-02-12', 'RAJAOMARIE', 'frais'),
(7, 'Calmar', 'poissons de mer', 1, '', 200000.00, '2023-05-20', '2024-12-12', 'MAHEFA', 'frais'),
(8, 'Capitaine', 'poissons de mer', 5, '', 250000.00, '2021-11-14', '2024-12-20', 'NIRAINA', 'frais'),
(10, 'Merlan', 'Poissons osseux', 1, '', 10000.00, '2020-07-30', '2025-03-27', 'Rabemananjara', 'congelé'),
(11, 'Lemba', 'poissons de mer', 1, '', 10000.00, '2019-01-21', '2025-02-22', 'RAKOTO', 'congelé'),
(12, 'Saumon frais', 'poissons de mer', 7, '', 25000.00, '2025-12-10', '2025-05-03', 'RAZOKY', 'frais');

-- --------------------------------------------------------

--
-- Structure de la table `utilisateurs`
--

DROP TABLE IF EXISTS `utilisateurs`;
CREATE TABLE IF NOT EXISTS `utilisateurs` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `nom_complet` varchar(100) NOT NULL,
  `role` enum('admin','employe') DEFAULT 'employe',
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Déchargement des données de la table `utilisateurs`
--

INSERT INTO `utilisateurs` (`id`, `username`, `password`, `nom_complet`, `role`) VALUES
(1, 'Manuel', '$2y$10$K3ublE9R5fRQjeuhN70roeLvypI2RNki9niR5V5qKouuOAbs0RV1G', 'Manuel', 'admin');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
