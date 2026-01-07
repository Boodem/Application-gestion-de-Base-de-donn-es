DROP SCHEMA IF EXISTS BD_SAE CASCADE;
CREATE SCHEMA BD_SAE;
SET search_path TO BD_SAE;

DROP TABLE IF EXISTS situation;
DROP TABLE IF EXISTS accord;
DROP TABLE IF EXISTS etudiant;


CREATE TABLE etudiant (
    id_etudiant SERIAL PRIMARY KEY,
    num_etudiant VARCHAR(20) UNIQUE NOT NULL,
    ine VARCHAR(20) UNIQUE NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    nom VARCHAR(50) NOT NULL,
    civilite VARCHAR(10),
    date_naissance DATE,
    departement VARCHAR(50),
    diplome VARCHAR(50) NOT NULL,
    annee_obtention INT NOT NULL,
    telephone VARCHAR(20),
    email VARCHAR(100),
    adresse TEXT
);

CREATE TABLE situation (
    id_situation SERIAL PRIMARY KEY,
    id_etudiant INT NOT NULL,
    type_situation VARCHAR(30) NOT NULL
        CHECK (type_situation IN ('Emploi', 'Etudes', 'Sans activité')),
    poste VARCHAR(100),
    entreprise VARCHAR(100),
    diplome_prepare VARCHAR(100),
    date_mise_a_jour DATE DEFAULT CURRENT_DATE,
    
    FOREIGN KEY (id_etudiant) REFERENCES etudiant(id_etudiant) ON DELETE CASCADE
);

CREATE TABLE accord (
    id_accord SERIAL PRIMARY KEY,
    id_etudiant INT NOT NULL,
    vacataire BOOLEAN DEFAULT FALSE,
    proposition_stage BOOLEAN DEFAULT FALSE,
    invitation_evenement BOOLEAN DEFAULT FALSE,
    date_accord DATE DEFAULT CURRENT_DATE,
    
    FOREIGN KEY (id_etudiant) REFERENCES etudiant(id_etudiant) ON DELETE CASCADE
);


INSERT INTO etudiant 
(num_etudiant, ine, prenom, nom, civilite, date_naissance, departement, diplome, annee_obtention, telephone, email, adresse)
VALUES
('20201234', 'INE123456', 'Ninon', 'LEFEBVRE', 'Mme', '2006-03-15', 'Pas-de-Calais', 'BUT Informatique', 2025, '0601020304', 'ninon.lefebvre@mail.com', 'Warlus'),
('20204567', 'INE234567', 'Emilie', 'DUPONT', 'Mme', '2005-07-10', 'Nord', 'BUT Informatique', 2024, '0611223344', 'emilie.dupont@mail.com', 'Arras'),
('20207890', 'INE345678', 'Lucas', 'MARTIN', 'M.', '2004-11-22', 'Somme', 'BUT Informatique', 2023, '0622334455', 'lucas.martin@mail.com', 'Amiens'),
('20209999', 'INE456789', 'Sarah', 'BERNARD', 'Mme', '2003-05-30', 'Aisne', 'BUT Informatique', 2022, '0633445566', 'sarah.bernard@mail.com', 'Saint-Quentin'),
('20201111', 'INE567890', 'Thomas', 'PETIT', 'M.', '2002-09-18', 'Nord', 'BUT Informatique', 2021, '0644556677', 'thomas.petit@mail.com', 'Lille'),
('20206666', 'INE678901', 'Alice', 'MOREAU', 'Mme', '2005-02-20', 'Nord', 'BUT MMI', 2025, '0655667788', 'alice.moreau@mail.com', 'Lille'),
('20207777', 'INE789012', 'Bob', 'DUPUIS', 'M.', '2004-08-15', 'Pas-de-Calais', 'BUT MMI', 2024, '0666778899', 'bob.dupuis@mail.com', 'Arras'),
('20208888', 'INE890123', 'Clara', 'LECLERC', 'Mme', '2005-12-05', 'Somme', 'BUT MMI', 2025, '0677889900', 'clara.leclerc@mail.com', 'Amiens'),
('20209900', 'INE901234', 'David', 'ROUSSEAU', 'M.', '2003-04-10', 'Aisne', 'BUT MMI', 2023, '0688990011', 'david.rousseau@mail.com', 'Saint-Quentin'),
('20201010', 'INE012345', 'Eva', 'LAMBERT', 'Mme', '2004-11-25', 'Nord', 'BUT MMI', 2024, '0699001122', 'eva.lambert@mail.com', 'Lille');


INSERT INTO situation 
(id_etudiant, type_situation, poste, entreprise, diplome_prepare)
VALUES
(1, 'Emploi', 'Développeuse Java', 'Capgemini', NULL),
(2, 'Etudes', NULL, NULL, 'Master Informatique'),
(3, 'Sans activité', NULL, NULL, NULL),
(4, 'Emploi', 'Administratrice systèmes', 'OVHcloud', NULL),
(5, 'Etudes', NULL, NULL, 'Licence professionnelle Dev Web'),
(6, 'Etudes', NULL, NULL, 'Licence MMI'),
(7, 'Emploi', 'Designer Web', 'Agence Pixel', NULL),
(8, 'Sans activité', NULL, NULL, NULL),
(9, 'Emploi', 'Développeur Multimedia', 'Studio Graphique', NULL),
(10, 'Etudes', NULL, NULL, 'Master MMI');


INSERT INTO accord
(id_etudiant, vacataire, proposition_stage, invitation_evenement)
VALUES
(1, TRUE, TRUE, TRUE),
(2, FALSE, TRUE, TRUE),
(3, FALSE, FALSE, FALSE),
(4, TRUE, FALSE, TRUE),
(5, FALSE, TRUE, FALSE),
(6, FALSE, TRUE, TRUE),
(7, TRUE, FALSE, TRUE),
(8, FALSE, FALSE, FALSE),
(9, TRUE, TRUE, TRUE),
(10, FALSE, TRUE, FALSE);


SELECT * FROM etudiant;
SELECT * FROM situation;
SELECT * FROM accord;
