-- =============================================
-- BANCO: Sistema Escolar - 4 Tabelas
-- Estrutura: Curso -> Turma -> Aluno -> Nota
-- =============================================

CREATE DATABASE IF NOT EXISTS db_escola;
USE db_escola;

CREATE TABLE curso (
    id_curso   INT AUTO_INCREMENT PRIMARY KEY,
    nome       VARCHAR(100) NOT NULL,
    duracao    INT NOT NULL COMMENT 'Duração em semestres'
);

CREATE TABLE turma (
    id_turma   INT AUTO_INCREMENT PRIMARY KEY,
    nome       VARCHAR(20) NOT NULL,
    periodo    VARCHAR(20) NOT NULL,
    id_curso   INT NOT NULL,
    FOREIGN KEY (id_curso) REFERENCES curso(id_curso)
);

CREATE TABLE aluno (
    id_aluno   INT AUTO_INCREMENT PRIMARY KEY,
    nome       VARCHAR(100) NOT NULL,
    matricula  VARCHAR(20) NOT NULL,
    id_turma   INT NOT NULL,
    FOREIGN KEY (id_turma) REFERENCES turma(id_turma)
);

CREATE TABLE nota (
    id_nota    INT AUTO_INCREMENT PRIMARY KEY,
    disciplina VARCHAR(100) NOT NULL,
    valor      DECIMAL(4,2) NOT NULL,
    id_aluno   INT NOT NULL,
    FOREIGN KEY (id_aluno) REFERENCES aluno(id_aluno)
);

-- =============================================
-- DADOS DE EXEMPLO
-- =============================================

INSERT INTO curso (nome, duracao) VALUES
('Analise e Desenvolvimento de Sistemas', 4),
('Engenharia de Software', 8),
('Ciencia da Computacao', 8);

INSERT INTO turma (nome, periodo, id_curso) VALUES
('ADS-A', 'Noturno', 1),
('ADS-B', 'Vespertino', 1),
('ES-A',  'Matutino', 2),
('CC-A',  'Matutino', 3);

INSERT INTO aluno (nome, matricula, id_turma) VALUES
('Lucas Oliveira',   '2024001', 1),
('Mariana Costa',    '2024002', 1),
('Felipe Torres',    '2024003', 1),
('Juliana Ramos',    '2024004', 2),
('Paulo Souza',      '2024005', 2),
('Beatriz Lima',     '2024006', 3),
('Ricardo Alves',    '2024007', 4);

INSERT INTO nota (disciplina, valor, id_aluno) VALUES
('Programacao Orientada a Objetos', 8.5, 1),
('Banco de Dados',                  7.0, 1),
('Programacao Orientada a Objetos', 9.0, 2),
('Banco de Dados',                  6.5, 2),
('Programacao Orientada a Objetos', 5.0, 3),
('Banco de Dados',                  8.0, 3),
('Estrutura de Dados',              7.5, 4),
('Banco de Dados',                  9.0, 4),
('Estrutura de Dados',              6.0, 5),
('Algoritmos',                      8.5, 6),
('Calculo',                         7.0, 7);
