--Fonctions 
CREATE OR REPLACE FUNCTION calculer_age_etudiant(id_etud INT)
RETURNS INT AS $$
DECLARE
    age_etud INT;
BEGIN
    SELECT EXTRACT(YEAR FROM age(date_naissance))
    INTO age_etud
    FROM etudiant
    WHERE id_etudiant = id_etud;

    RETURN age_etud;
END;
$$ LANGUAGE plpgsql;

-- Test calculer_age_etudiant
\echo '===== TEST : calculer_age_etudiant ====='
SELECT id_etudiant, calculer_age_etudiant(id_etudiant) AS age FROM etudiant;


-----------------------------------------------------------------------------------------------

CREATE OR REPLACE FUNCTION nb_etudiants_par_diplome(p_diplome VARCHAR)
RETURNS INT AS $$
DECLARE
    total INT;
BEGIN
    SELECT COUNT(*)
    INTO total
    FROM etudiant
    WHERE diplome = p_diplome;

    RETURN total;
END;
$$ LANGUAGE plpgsql;

-- Test nb_etudiants_par_diplome
\echo '===== TEST : nb_etudiants_par_diplome ====='
SELECT 'BUT Informatique' AS diplome, nb_etudiants_par_diplome('BUT Informatique') AS total;


-----------------------------------------------------------------------------------------------
CREATE OR REPLACE FUNCTION situation_actuelle(id_etud INT)
RETURNS VARCHAR AS $$
DECLARE
    sit VARCHAR;
BEGIN
    SELECT type_situation
    INTO sit
    FROM situation
    WHERE id_etudiant = id_etud
    ORDER BY date_mise_a_jour DESC
    LIMIT 1;

    RETURN sit;
END;
$$ LANGUAGE plpgsql;

-- Test situation_actuelle
\echo '===== TEST : situation_actuelle ====='
SELECT id_etudiant, situation_actuelle(id_etudiant) AS situation_actuelle FROM etudiant;

-----------------------------------------------------------------------------------------------
CREATE OR REPLACE FUNCTION nb_etudiants_en_emploi()
RETURNS INT AS $$
DECLARE
    total INT;
BEGIN
    SELECT COUNT(*)
    INTO total
    FROM situation
    WHERE type_situation = 'Emploi';

    RETURN total;
END;
$$ LANGUAGE plpgsql;


-- Test nb_etudiants_en_emploi
\echo '===== TEST : nb_etudiants_en_emploi ====='
SELECT nb_etudiants_en_emploi() AS total_en_emploi;
-----------------------------------------------------------------------------------------------
CREATE OR REPLACE FUNCTION est_contactable(id_etud INT)
RETURNS BOOLEAN AS $$
DECLARE
    ok BOOLEAN;
BEGIN
    SELECT (vacataire OR proposition_stage OR invitation_evenement)
    INTO ok
    FROM accord
    WHERE id_etudiant = id_etud;

    RETURN ok;
END;
$$ LANGUAGE plpgsql;

-- Test est_contactable
\echo '===== TEST : est_contactable ====='
SELECT id_etudiant, est_contactable(id_etudiant) AS contactable FROM etudiant ;


-----------------------------------------------------------------------------------------------
CREATE OR REPLACE FUNCTION anciennete_diplome(id_etud INT)
RETURNS INT AS $$
DECLARE
    annee INT;
BEGIN
    SELECT annee_obtention
    INTO annee
    FROM etudiant
    WHERE id_etudiant = id_etud;

    RETURN EXTRACT(YEAR FROM CURRENT_DATE) - annee;
END;
$$ LANGUAGE plpgsql;

-- Test anciennete_diplome
\echo '===== TEST : anciennete_diplome ====='
SELECT id_etudiant, anciennete_diplome(id_etudiant) AS anciennete FROM etudiant;

-----------------------------------------------------------------------------------------------
--Triggers
CREATE OR REPLACE FUNCTION trg_date_situation()
RETURNS TRIGGER AS $$
BEGIN
    NEW.date_mise_a_jour := CURRENT_DATE;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

DROP TRIGGER IF EXISTS maj_date_situation ON situation;
CREATE TRIGGER maj_date_situation
BEFORE INSERT OR UPDATE ON situation
FOR EACH ROW
EXECUTE FUNCTION trg_date_situation();

-- Test trigger date_situation
\echo '===== TEST TRIGGER : trg_date_situation ====='
INSERT INTO situation(id_etudiant, type_situation, poste) VALUES (1,'Emploi','Dev Java');
SELECT id_situation, id_etudiant, type_situation, poste, date_mise_a_jour FROM situation WHERE id_etudiant=1;


-----------------------------------------------------------------------------------------------

CREATE OR REPLACE FUNCTION trigger_nom_majuscule()
RETURNS TRIGGER AS $$
BEGIN
    NEW.nom := upper(NEW.nom);
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

DROP TRIGGER IF EXISTS nom_format ON etudiant;
CREATE TRIGGER nom_format
BEFORE INSERT OR UPDATE ON etudiant
FOR EACH ROW
EXECUTE FUNCTION trigger_nom_majuscule();


-- Test trigger nom majuscule
\echo '===== TEST TRIGGER : trigger_nom_majuscule ====='
INSERT INTO etudiant (num_etudiant, ine, prenom, nom, diplome, annee_obtention)
VALUES ('20299999','INE888888','jean','pascal','BUT Informatique',2025);
SELECT id_etudiant, prenom, nom FROM etudiant WHERE num_etudiant='20299999';

-----------------------------------------------------------------------------------------------
CREATE OR REPLACE FUNCTION trg_situation_poste_defaut()
RETURNS TRIGGER AS $$
BEGIN
    IF NEW.type_situation = 'Emploi' AND NEW.poste IS NULL THEN
        NEW.poste := 'Poste non précisé';
    END IF;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

DROP TRIGGER IF EXISTS maj_poste_defaut ON situation;
CREATE TRIGGER maj_poste_defaut
BEFORE INSERT OR UPDATE ON situation
FOR EACH ROW
EXECUTE FUNCTION trg_situation_poste_defaut();

-- Test trigger poste défaut
\echo '===== TEST TRIGGER : trg_situation_poste_defaut ====='
INSERT INTO situation(id_etudiant, type_situation) VALUES (2,'Emploi');
SELECT id_situation, id_etudiant, type_situation, poste FROM situation WHERE id_etudiant=2;

-----------------------------------------------------------------------------------------------
CREATE OR REPLACE FUNCTION trg_verifier_email()
RETURNS TRIGGER AS $$
BEGIN
    IF NEW.email IS NOT NULL THEN
        IF NEW.email NOT LIKE '%@%.%' THEN
            RAISE EXCEPTION 'Format d email invalide';
        END IF;
    END IF;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

DROP TRIGGER IF EXISTS verifier_email ON etudiant;
CREATE TRIGGER verifier_email
BEFORE INSERT OR UPDATE ON etudiant
FOR EACH ROW
EXECUTE FUNCTION trg_verifier_email();



-- Test trigger email correct
\echo '===== TEST TRIGGER : trg_verifier_email (email correct) ====='
INSERT INTO etudiant (num_etudiant, ine, prenom, nom, email, diplome, annee_obtention)
VALUES ('20207777','INE777777','alice','martin','alice.martin@mail.com','BUT Informatique',2024);
SELECT id_etudiant, prenom, nom, email FROM etudiant WHERE num_etudiant='20207777';

-- Test trigger email incorrect (décommenter pour tester l'erreur)
\echo '===== TEST TRIGGER : trg_verifier_email (email incorrect) ====='
INSERT INTO etudiant (num_etudiant, ine, prenom, nom, email, diplome, annee_obtention)
VALUES ('20206666','INE666666','bob','dupont','bobdupontmail.com','BUT Informatique',2024);

-----------------------------------------------------------------------------------------------
CREATE OR REPLACE FUNCTION trg_apres_suppression_etudiant()
RETURNS TRIGGER AS $$
BEGIN
    RAISE NOTICE 'Etudiant supprimé : % % (id=%)',
        OLD.prenom, OLD.nom, OLD.id_etudiant;
    RETURN OLD;
END;
$$ LANGUAGE plpgsql;


DROP TRIGGER IF EXISTS apres_suppression_etudiant ON etudiant;
CREATE TRIGGER apres_suppression_etudiant
AFTER DELETE ON etudiant
FOR EACH ROW
EXECUTE FUNCTION trg_apres_suppression_etudiant();


-- Test trigger
\echo '===== TEST TRIGGER : AFTER DELETE ====='
DELETE FROM etudiant WHERE id_etudiant = 8;



\echo 'contenu de la table etudiant'
SELECT * FROM etudiant;

\echo 'contenu de la table situation'
SELECT * FROM situation;

\echo 'contenu de la table accord'
SELECT * FROM accord;