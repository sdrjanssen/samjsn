-- Test gebruikers (wachtwoord is 'wachtwoord123' voor beiden, maar encrypted)
-- Kassamedewerker
INSERT INTO gebruikers (id, gebruikersnaam, wachtwoord, email) VALUES
    (1, 'kassa01', '$2a$12$FYIUE.laeIu/ZsNJR96Ew.h0swdWh4kqrSPIsMDl91DMtJSU7LkxC', 'kassa01@autogarage.nl');

INSERT INTO gebruiker_rollen (gebruiker_id, rol) VALUES (1, 'KASSAMEDEWERKER');

-- Monteur
INSERT INTO gebruikers (id, gebruikersnaam, wachtwoord, email) VALUES
    (2, 'monteur01', '$2a$12$FYIUE.laeIu/ZsNJR96Ew.h0swdWh4kqrSPIsMDl91DMtJSU7LkxC', 'monteur01@autogarage.nl');

INSERT INTO gebruiker_rollen (gebruiker_id, rol) VALUES (2, 'MONTEUR');

-- Test klanten
INSERT INTO klanten (id, naam, telefoonnummer, email) VALUES
                                                          (1, 'Jan Jansen', '0612345678', 'jan.jansen@example.com'),
                                                          (2, 'Marie Pieters', '0687654321', 'marie.pieters@example.com'),
                                                          (3, 'Piet de Vries', '0623456789', 'piet.devries@example.com');

-- Test auto's
INSERT INTO autos (id, kenteken, merk, model, bouwjaar, klant_id) VALUES
                                                                      (1, 'AB-123-CD', 'Toyota', 'Corolla', 2020, 1),
                                                                      (2, 'XY-456-ZW', 'Volkswagen', 'Golf', 2018, 2),
                                                                      (3, 'PQ-789-RS', 'BMW', '3 Serie', 2019, 3);

-- Test keuringen
INSERT INTO keuringen (id, auto_id, keuringsdatum, goedgekeurd, prijs) VALUES
                                                                           (1, 1, '2025-07-01', false, 45.0),
                                                                           (2, 2, '2025-07-05', true, 45.0);

-- Test tekortkomingen
INSERT INTO tekortkomingen (id, keuring_id, beschrijving, geschatte_kosten) VALUES
                                                                                (1, 1, 'Remschijven versleten', 350.00),
                                                                                (2, 1, 'Uitlaat lekt', 200.00);

-- Test reparaties
INSERT INTO reparaties (id, auto_id, startdatum, status, totaalprijs) VALUES
                                                                          (1, 1, '2025-07-10', 'IN_AFWACHTING', 0.0),
                                                                          (2, 2, '2025-07-08', 'VOLTOOID', 150.0);

-- Test reparatiehandelingen
INSERT INTO reparatiehandelingen (id, naam, prijs, reparatie_id) VALUES
                                                                     (1, 'Oliebeurt', 75.0, 2),
                                                                     (2, 'Remschijven vervangen', 250.0, 1);

-- Sequenties resetten
ALTER SEQUENCE gebruikers_id_seq RESTART WITH 3;
ALTER SEQUENCE klanten_id_seq RESTART WITH 4;
ALTER SEQUENCE autos_id_seq RESTART WITH 4;
ALTER SEQUENCE keuringen_id_seq RESTART WITH 3;
ALTER SEQUENCE tekortkomingen_id_seq RESTART WITH 3;
ALTER SEQUENCE reparaties_id_seq RESTART WITH 3;
ALTER SEQUENCE reparatiehandelingen_id_seq RESTART WITH 3;