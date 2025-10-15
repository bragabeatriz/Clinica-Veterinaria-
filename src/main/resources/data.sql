-- Animais
INSERT INTO ANIMAL (nome, especie, raca, idade, nome_dono) 
VALUES ('Caramelo', 'Cachorro', 'Vira-lata', 4, 'Paula');

INSERT INTO ANIMAL (nome, especie, raca, idade, nome_dono) 
VALUES ('Mingau', 'Gato', 'Persa', 2, 'João');

INSERT INTO ANIMAL (nome, especie, raca, idade, nome_dono) 
VALUES ('Nina', 'Cachorro', 'Poodle', 6, 'Maria');

-- Consultas
INSERT INTO CONSULTA (data, diagnostico, tratamento, animal_id) 
VALUES ('2025-08-01', 'Otite', 'Antibiótico', 1);

INSERT INTO CONSULTA (data, diagnostico, tratamento, animal_id) 
VALUES ('2025-08-05', 'Resfriado', 'Xarope', 2);

INSERT INTO CONSULTA (data, diagnostico, tratamento, animal_id) 
VALUES ('2025-08-07', 'Vacinação', 'Vacina polivalente', 3);
