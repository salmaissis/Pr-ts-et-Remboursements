CREATE TABLE client (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100),
    categorie VARCHAR(50),
    ville VARCHAR(50)
);

CREATE TABLE pret (
    id SERIAL PRIMARY KEY,
    client_id INT,
    montant DECIMAL(10,2),
    taux DECIMAL(5,2),
    date_debut DATE,
    FOREIGN KEY (client_id) REFERENCES client(id)
);

CREATE TABLE remboursement (
    id SERIAL PRIMARY KEY,
    pret_id INT,
    date_remboursement DATE,
    montant DECIMAL(10,2),
    FOREIGN KEY (pret_id) REFERENCES pret(id)
);
