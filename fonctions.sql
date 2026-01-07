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

-----------------------------------------------------------------------------------------------
--Triggers
CREATE OR REPLACE FUNCTION trg_date_situation()
RETURNS TRIGGER AS $$
BEGIN
    NEW.date_mise_a_jour := CURRENT_DATE;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER maj_date_situation
BEFORE INSERT OR UPDATE ON situation
FOR EACH ROW
EXECUTE FUNCTION trg_date_situation();



-----------------------------------------------------------------------------------------------

CREATE OR REPLACE FUNCTION trigger_nom_majuscule()
RETURNS TRIGGER AS $$
BEGIN
    NEW.nom := upper(NEW.nom);
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER nom_format
BEFORE INSERT OR UPDATE ON etudiant
FOR EACH ROW
EXECUTE FUNCTION trigger_nom_majuscule();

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

CREATE TRIGGER maj_poste_defaut
BEFORE INSERT OR UPDATE ON situation
FOR EACH ROW
EXECUTE FUNCTION trg_situation_poste_defaut();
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

CREATE TRIGGER verifier_email
BEFORE INSERT OR UPDATE ON etudiant
FOR EACH ROW
EXECUTE FUNCTION trg_verifier_email();
