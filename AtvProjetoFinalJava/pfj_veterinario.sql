-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Tempo de geração: 01-Dez-2026 às 20:29
-- Versão do servidor: 10.4.32-MariaDB
-- versão do PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Banco de dados: `pfj_veterinario`
--
CREATE DATABASE IF NOT EXISTS `pfj_veterinario` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `pfj_veterinario`;

-- --------------------------------------------------------

--
-- Estrutura da tabela `animal`
--

CREATE TABLE `animal` (
  `id_ani` int(3) NOT NULL,
  `nome_ani` varchar(50) NOT NULL,
  `especie_ani` varchar(30) NOT NULL,
  `raca_ani` varchar(30) DEFAULT NULL,
  `peso_ani` decimal(10,0) NOT NULL,
  `porte_ani` varchar(30) NOT NULL,
  `idade_ani` int(3) NOT NULL,
  `sexo_ani` varchar(10) NOT NULL,
  `id_cli` int(3) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Extraindo dados da tabela `animal`
--

INSERT INTO `animal` (`id_ani`, `nome_ani`, `especie_ani`, `raca_ani`, `peso_ani`, `porte_ani`, `idade_ani`, `sexo_ani`, `id_cli`) VALUES
(1, 'Rex', 'Cachorro', 'Labrador', 32, 'Grande', 5, 'Macho', 1),
(2, 'Luna', 'Gato', 'Siamês', 4, 'Pequeno', 3, 'Fêmea', 1),
(3, 'Mel', 'Cachorro', 'Poodle', 8, 'Pequeno', 4, 'Fêmea', 2),
(4, 'Thor', 'Cachorro', 'Pastor Alemão', 35, 'Grande', 6, 'Macho', 2),
(5, 'Nina', 'Gato', 'Persa', 5, 'Pequeno', 2, 'Fêmea', 3),
(6, 'Bob', 'Cachorro', 'Beagle', 14, 'Médio', 3, 'Macho', 3),
(7, 'Amora', 'Cachorro', 'Shih Tzu', 6, 'Pequeno', 2, 'Fêmea', 4),
(8, 'Max', 'Cachorro', 'Golden Retriever', 30, 'Grande', 7, 'Macho', 5),
(9, 'Mimi', 'Gato', 'SRD', 4, 'Pequeno', 1, 'Fêmea', 5),
(10, 'Pipoca', 'Coelho', 'Mini Lop', 2, 'Pequeno', 2, 'Fêmea', 6),
(11, 'Billy', 'Cachorro', 'Pinscher', 4, 'Pequeno', 5, 'Macho', 7),
(12, 'Simba', 'Gato', 'Maine Coon', 7, 'Médio', 3, 'Macho', 8),
(13, 'Belinha', 'Cachorro', 'Yorkshire', 3, 'Pequeno', 6, 'Fêmea', 9),
(14, 'Nego', 'Cachorro', 'Bulldog Francês', 12, 'Médio', 4, 'Macho', 10),
(15, 'Kiwi', 'Ave', 'Calopsita', 1, 'Pequeno', 2, 'Macho', 10);

-- --------------------------------------------------------

--
-- Estrutura da tabela `cliente`
--

CREATE TABLE `cliente` (
  `id_cli` int(3) NOT NULL,
  `nome_cli` varchar(50) NOT NULL,
  `cpf_cli` varchar(15) NOT NULL,
  `tel_cli` varchar(16) NOT NULL,
  `email_cli` varchar(60) NOT NULL,
  `end_cli` varchar(75) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Extraindo dados da tabela `cliente`
--

INSERT INTO `cliente` (`id_cli`, `nome_cli`, `cpf_cli`, `tel_cli`, `email_cli`, `end_cli`) VALUES
(1, 'Carlos Eduardo Martins', '52998224725', '(14) 99123-4567', 'carlos.martins@email.com', 'Rua Paraná, 120 - Centro, Ourinhos/SP'),
(2, 'Mariana Oliveira Santos', '16899535009', '(14) 99234-5678', 'mariana.santos@email.com', 'Rua Amazonas, 245 - Vila Perino, Ourinhos/SP'),
(3, 'Roberto Almeida Costa', '11144477735', '(14) 99345-6789', 'roberto.costa@email.com', 'Avenida Domingos Camerlingo, 530 - Ourinhos/SP'),
(4, 'Fernanda Ribeiro Lima', '93541134780', '(14) 99456-7890', 'fernanda.lima@email.com', 'Rua São Paulo, 87 - Centro, Ourinhos/SP'),
(5, 'Lucas Ferreira Souza', '12345678909', '(14) 99567-8901', 'lucas.souza@email.com', 'Rua Paraná, 310 - Jardim Paulista, Ourinhos/SP'),
(6, 'Patricia Gomes Oliveira', '98765432100', '(14) 99678-9012', 'patricia.oliveira@email.com', 'Rua Rio de Janeiro, 155 - Ourinhos/SP'),
(7, 'André Luiz Barbosa', '39053344705', '(14) 99789-0123', 'andre.barbosa@email.com', 'Avenida Jacinto Sá, 420 - Ourinhos/SP'),
(8, 'Juliana Mendes Rocha', '28625567008', '(14) 99890-1234', 'juliana.rocha@email.com', 'Rua Ceará, 92 - Ourinhos/SP'),
(9, 'Ricardo Pereira Alves', '45317828720', '(14) 99901-2345', 'ricardo.alves@email.com', 'Rua Maranhão, 180 - Ourinhos/SP'),
(10, 'Camila Rodrigues Silva', '74682489070', '(14) 99012-3456', 'camila.silva@email.com', 'Rua Minas Gerais, 270 - Ourinhos/SP');

-- --------------------------------------------------------

--
-- Estrutura da tabela `consultas`
--

CREATE TABLE `consultas` (
  `id_cons` int(5) NOT NULL,
  `id_cli` int(3) NOT NULL,
  `id_vet` int(3) DEFAULT NULL,
  `id_ani` int(5) NOT NULL,
  `desc_cons` text NOT NULL,
  `diag_cons` text DEFAULT NULL,
  `valor_cons` decimal(6,0) DEFAULT NULL,
  `status_cons` varchar(20) NOT NULL DEFAULT 'Agendado'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Extraindo dados da tabela `consultas`
--

INSERT INTO `consultas` (`id_cons`, `id_cli`, `id_vet`, `id_ani`, `desc_cons`, `diag_cons`, `valor_cons`, `status_cons`) VALUES
(1, 1, 1, 1, 'Consulta de rotina e avaliação geral.', 'Animal saudável, vacinação em dia.', 120, 'Finalizada'),
(2, 1, 2, 2, 'Avaliação de coceira frequente.', 'Dermatite leve.', 180, 'Finalizada'),
(3, 2, 1, 3, 'Avaliação preventiva.', 'Animal saudável.', 100, 'Finalizada'),
(4, 2, 3, 4, 'Avaliação de dificuldade para caminhar.', 'Necessita de exames ortopédicos.', 220, 'Em andamento'),
(5, 3, 4, 5, 'Avaliação de cansaço e respiração.', 'Necessita de investigação cardíaca.', 250, 'Agendado'),
(6, 3, 1, 6, 'Consulta de rotina.', 'Animal saudável.', 110, 'Finalizada'),
(7, 4, 2, 7, 'Avaliação de queda de pelos.', 'Suspeita de dermatite.', 160, 'Finalizada'),
(8, 5, 1, 8, 'Avaliação geral e vacinação.', 'Vacinação realizada.', 150, 'Finalizada'),
(9, 5, 1, 9, 'Avaliação de irritação na pele.', 'Doença fatal', 900, 'Finalizada'),
(10, 6, 1, 10, 'Avaliação de alimentação e peso.', 'Animal saudável.', 100, 'Finalizada'),
(11, 7, 5, 11, 'Avaliação para procedimento cirúrgico.', 'Necessita de exames pré-operatórios.', 300, 'Agendado'),
(12, 8, 1, 12, 'Consulta de rotina.', 'Animal saudável.', 120, 'Finalizada'),
(13, 9, 3, 13, 'Avaliação de desconforto nas patas.', 'Suspeita de alteração ortopédica.', 200, 'Em andamento'),
(14, 10, 4, 14, 'Avaliação de dificuldade respiratória.', 'Necessita de exames complementares.', 230, 'Agendado'),
(15, 10, 1, 15, 'Avaliação geral da ave.', 'Animal saudável.', 130, 'Finalizada'),
(16, 1, 1, 1, 'Retorno para acompanhamento clínico.', 'Evolução satisfatória.', 80, 'Finalizada'),
(17, 2, 2, 3, 'Retorno para avaliação dermatológica.', 'Melhora no quadro dermatológico.', 90, 'Finalizada'),
(18, 3, 4, 6, 'Avaliação cardíaca preventiva.', NULL, 220, 'Agendado'),
(19, 5, 5, 8, 'Avaliação de lesão na pata.', NULL, 280, 'Agendado'),
(20, 8, 1, 12, 'Retorno para avaliação de peso.', 'Necessita de acompanhamento alimentar.', 100, 'Finalizada');

-- --------------------------------------------------------

--
-- Estrutura da tabela `veterinario`
--

CREATE TABLE `veterinario` (
  `id_vet` int(3) NOT NULL,
  `nome_vet` varchar(50) NOT NULL,
  `tel_vet` varchar(16) NOT NULL,
  `email_vet` varchar(60) NOT NULL,
  `espe_vet` varchar(60) NOT NULL,
  `crmv_vet` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Extraindo dados da tabela `veterinario`
--

INSERT INTO `veterinario` (`id_vet`, `nome_vet`, `tel_vet`, `email_vet`, `espe_vet`, `crmv_vet`) VALUES
(1, 'Dr. Marcelo Henrique', '(14) 98111-2222', 'marcelo@clinicavet.com', 'Clínica Geral', 'CRMV-SP 12345'),
(2, 'Dra. Ana Paula Mendes', '(14) 98222-3333', 'ana@clinicavet.com', 'Dermatologia Veterinária', 'CRMV-SP 23456'),
(3, 'Dr. Felipe Augusto', '(14) 98333-4444', 'felipe@clinicavet.com', 'Ortopedia Veterinária', 'CRMV-SP 34567'),
(4, 'Dra. Beatriz Carvalho', '(14) 98444-5555', 'beatriz@clinicavet.com', 'Cardiologia Veterinária', 'CRMV-SP 45678'),
(5, 'Dr. Gustavo Ribeiro', '(14) 98555-6666', 'gustavo@clinicavet.com', 'Cirurgia Veterinária', 'CRMV-SP 56789');

--
-- Índices para tabelas despejadas
--

--
-- Índices para tabela `animal`
--
ALTER TABLE `animal`
  ADD PRIMARY KEY (`id_ani`),
  ADD KEY `id_cli` (`id_cli`);

--
-- Índices para tabela `cliente`
--
ALTER TABLE `cliente`
  ADD PRIMARY KEY (`id_cli`);

--
-- Índices para tabela `consultas`
--
ALTER TABLE `consultas`
  ADD PRIMARY KEY (`id_cons`),
  ADD KEY `id_cli` (`id_cli`),
  ADD KEY `id_vet` (`id_vet`),
  ADD KEY `id_ani` (`id_ani`);

--
-- Índices para tabela `veterinario`
--
ALTER TABLE `veterinario`
  ADD PRIMARY KEY (`id_vet`);

--
-- AUTO_INCREMENT de tabelas despejadas
--

--
-- AUTO_INCREMENT de tabela `animal`
--
ALTER TABLE `animal`
  MODIFY `id_ani` int(3) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT de tabela `cliente`
--
ALTER TABLE `cliente`
  MODIFY `id_cli` int(3) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT de tabela `consultas`
--
ALTER TABLE `consultas`
  MODIFY `id_cons` int(5) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=26;

--
-- AUTO_INCREMENT de tabela `veterinario`
--
ALTER TABLE `veterinario`
  MODIFY `id_vet` int(3) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- Restrições para despejos de tabelas
--

--
-- Limitadores para a tabela `animal`
--
ALTER TABLE `animal`
  ADD CONSTRAINT `animal_ibfk_1` FOREIGN KEY (`id_cli`) REFERENCES `cliente` (`id_cli`);

--
-- Limitadores para a tabela `consultas`
--
ALTER TABLE `consultas`
  ADD CONSTRAINT `consultas_ibfk_1` FOREIGN KEY (`id_cli`) REFERENCES `cliente` (`id_cli`),
  ADD CONSTRAINT `consultas_ibfk_2` FOREIGN KEY (`id_vet`) REFERENCES `veterinario` (`id_vet`),
  ADD CONSTRAINT `consultas_ibfk_3` FOREIGN KEY (`id_ani`) REFERENCES `animal` (`id_ani`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
