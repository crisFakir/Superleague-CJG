--  view para jogadores e equipas

CREATE VIEW vTeamPlayers
AS
SELECT 
	Team.name as 'Equipa',
	Player.name as 'Jogador',
	Contract.start_date as 'Inicio do contrato',
	Contract.end_date as 'Fim do contrato'
	
FROM Contract 
	INNER JOIN Player ON Contract.player_id = Player.id
	INNER JOIN Team ON Contract.team_id = Team.id;
	
SELECT * FROM vTeamPlayers;

--  view para ver todos os jogos e temporadas

CREATE VIEW vFixtureMatches
AS
SELECT 
	Fixture.[number] as 'Jornada',
	Match.id as 'Jogo'
	
FROM [Match] 
	INNER JOIN Fixture ON [Match].fixture_id = Fixture.id

	
SELECT * FROM vFixtureMatches;


CREATE VIEW vStadiumMatches
AS
SELECT 
	Stadium.name as 'Estadio',
	Match.id as 'Jogo',
	Match.full_time_result as 'Resultado's
	
FROM [Match] 
	INNER JOIN Stadium ON [Match].stadium_id = Stadium.name
	INNER JOIN Team ON Match.host_team_id = Team.id 
	
SELECT * FROM vStadiumMatches










