

-- Inserir na tabela Player

INSERT INTO Player 
	(name, date_of_birth,nationality, shirt_number , position)
VALUES
	('Marega', '1997-02-10', 'Portuguesa', 17, 'Avançado')
	
-- Inserir na tabela Stadium

INSERT INTO Stadium 
	(name, street_name, number, city, country)
VALUES
	('Estadio do Dragão', 'Rua dos Dragões', 12 , 'Porto', 'Portugal')

-- Inserir na tabela Team

INSERT INTO Team
	(name , stadium_id , manager, points)
VALUES
	('F.C.Porto', 2 , 'José Mourinho', 0)
	
-- Inserir na tabela Fixture
	
INSERT INTO Fixture 
	(number)
VALUES
	(1)
	
	