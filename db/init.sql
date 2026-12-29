CREATE TABLE IF NOT EXISTS salles (
  id SERIAL PRIMARY KEY,
  nom VARCHAR(100) NOT NULL,
  capacite INTEGER NOT NULL CHECK (capacite > 0)
);
INSERT INTO salles (nom, capacite) VALUES ('Salle A', 30), ('Salle B', 20);
