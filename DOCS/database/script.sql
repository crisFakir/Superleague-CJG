<<<<<<< HEAD
Use master
DROP DATABASE SuperLague
CREATE DATABASE SuperLeague
USE SuperLeague

-- Criação da tabela de Jornada
CREATE TABLE Fixture(
                        id 		int IDENTITY(1,1) CONSTRAINT PK_Fixture_id 	PRIMARY KEY,
                        number	int 										UNIQUE
);

-- Criação da Tabela estadio
CREATE TABLE Stadium (
                         id 			int 		IDENTITY(1,1) CONSTRAINT PK_Stadium_id 	PRIMARY KEY,
                         name 		varchar(50) 										NOT NULL,
                         street_name 	varchar(50)  										NOT NULL,
                         number 		int 												NOT NULL,
                         postal_code	VARCHAR(50)											NOT NULL,
                         city 			varchar(50)  										NOT NULL,
                         country 		varchar(50)  										NOT NULL,
);

-- Criação da tabela Equipa
CREATE TABLE Team (
                      id                INT  IDENTITY(1,1)  CONSTRAINT PK_Team_id  			PRIMARY KEY,
                      stadium_id        INT  				CONSTRAINT FK_Team_Stadium_id  	REFERENCES Stadium(id) ON UPDATE CASCADE ON DELETE CASCADE,
                      name 				VARCHAR(50) 										NOT NULL,
                      manager			VARCHAR(50) 										NOT NULL,
                      points 			INT 												NOT NULL
);


-- Criação da tabela Jogador
CREATE TABLE  Player (
                         id              INT  IDENTITY(1,1)  CONSTRAINT PK_Player_id  		PRIMARY KEY,
                         name 			VARCHAR(50) 										NOT NULL,
                         date_of_birth  	VARCHAR(50)											NOT NULL,
                         nationality		VARCHAR(50)											NOT NULL,
                         shirt_number 	INT													NOT NULL,
                         position		VARCHAR(50)											NOT NULL
);

-- Criação da tabela Contrato
CREATE TABLE Contract (
                          team_id INT,
                          player_id INT,
                          CONSTRAINT PK_Contract_id PRIMARY KEY (team_id, player_id),
                          CONSTRAINT FK_Contract_team_id
                              FOREIGN KEY (team_id) REFERENCES  Team(id) ON UPDATE CASCADE ON DELETE CASCADE,
                          CONSTRAINT FK_Contract_player_id
                              FOREIGN KEY (player_id) REFERENCES Player(id) ON UPDATE CASCADE ON DELETE CASCADE,

                          start_date 	VARCHAR(50) 			NOT NULL,
                          end_date	VARCHAR(50)				NOT NULL
);

-- Criação da tabela de Convocatória
CREATE TABLE CallUp (
                        id              INT  IDENTITY(1,1)  CONSTRAINT PK_CallUp_id   PRIMARY KEY,
                        type 			VARCHAR(50) 			NOT NULL,
);

-- Criação da tabela que representa a relação de muitos para muitos das tabelas Convocatória e Jogador
CREATE TABLE CallUp_Player (
                               callUp_id INT,
                               player_id INT,
                               CONSTRAINT PK_CallUp_Player_id PRIMARY KEY (callUp_id, player_id),
                               CONSTRAINT FK_CallUp_Player_callUp_id
                                   FOREIGN KEY (callUp_id) REFERENCES  CallUp(id) ON UPDATE CASCADE ON DELETE CASCADE,
                               CONSTRAINT FK_CallUp_Player_player_id
                                   FOREIGN KEY (player_id) REFERENCES Player(id) ON UPDATE CASCADE ON DELETE CASCADE,
);



-- Criação da tabela Jogo
CREATE TABLE Match (
                       id              INT  IDENTITY(1,1)  CONSTRAINT PK_Match_id   PRIMARY KEY,
                       stadium_id 		INT  				CONSTRAINT FK_Match_stadium_id REFERENCES Stadium(id) ON UPDATE CASCADE ON DELETE CASCADE,
                       fixture_id		INT 				CONSTRAINT FK_Match_fixture_id REFERENCES Fixture(id) ON UPDATE CASCADE ON DELETE CASCADE,
                       host_team_id	INT					CONSTRAINT FK_Match_host_team_id REFERENCES CallUp(id) ,
                       away_team_id	INT					CONSTRAINT FK_Match_away_team_id REFERENCES CallUp(id) ,
                       date 			DATE			NOT NULL,
                       time			TIME			NOT NULL,
                       disallowed_goals	INT 		NOT NULL,
                       half_time_result	VARCHAR(50) NOT NULL,
                       full_time_result	VARCHAR(50)	NOT NULL,
                       state			VARCHAR(50)		NOT NULL
);


-- Criação da tabela de Tipo de Evento
CREATE TABLE MatchEventType (
                                id              INT  IDENTITY(1,1)  CONSTRAINT PK_Type_id   PRIMARY KEY,
                                name 			VARCHAR(50) 	NOT NULL,
);

-- Criação da tabela Evento
CREATE TABLE MatchEvent (
                            id              INT  IDENTITY(1,1)  CONSTRAINT PK_MatchEvent_id   PRIMARY KEY,
                            event_type		INT					CONSTRAINT FK_MatchEvent_event_type_id REFERENCES MatchEventType(id) ON UPDATE CASCADE ON DELETE CASCADE NULL,
                            player_id		INT  				CONSTRAINT FK_MatchEvent_player_id REFERENCES Player(id) ON UPDATE CASCADE ON DELETE CASCADE NULL,
                            match_id		INT 				CONSTRAINT FK_MatchEvent_match_id REFERENCES Match(id) ON UPDATE CASCADE ON DELETE CASCADE,
                            minutes 		VARCHAR(255)		NOT NULL,
                            part 			INT 				NOT NULL

);




=======
Use master
-- DROP DATABASE Teste
CREATE DATABASE SuperLeague
USE SuperLeague

CREATE TABLE Fixture(
  id 		int IDENTITY(1,1) CONSTRAINT PK_Fixture_id 	PRIMARY KEY,
  number	int 										UNIQUE NOT NULL
);

CREATE TABLE Stadium (
	id 			int 		IDENTITY(1,1) CONSTRAINT PK_Stadium_id 	PRIMARY KEY,
	name 			varchar(50) 										NOT NULL,
  street_name 	varchar(50)  										NOT NULL,
  number 		int 												NOT NULL,
  postal_code	VARCHAR(50)											NOT NULL,
  city 			varchar(50)  										NOT NULL,
  country 		varchar(50)  										NOT NULL,
);





CREATE TABLE Team (
      id                INT  IDENTITY(1,1)  CONSTRAINT PK_Team_id  			PRIMARY KEY,
      stadium_id        INT  				CONSTRAINT FK_Team_Stadium_id  	REFERENCES Stadium(id) ON UPDATE CASCADE ON DELETE CASCADE,
      name 				VARCHAR(50) 										NOT NULL,
      manager			VARCHAR(50) 										NOT NULL,
      points 			INT 												NOT NULL
);

CREATE TABLE  Player (
	id              INT  IDENTITY(1,1)  CONSTRAINT PK_Player_id  		PRIMARY KEY,
 	name 			VARCHAR(50) 										NOT NULL,
	date_of_birth  	VARCHAR(50)											NOT NULL,
	nationality		VARCHAR(50)											NOT NULL,
	shirt_number 	INT													NOT NULL,
	position		VARCHAR(50)											NOT NULL
);

CREATE TABLE Contract (
	team_id INT,
  	player_id INT,
  		CONSTRAINT PK_Contract_id PRIMARY KEY (team_id, player_id),
  		CONSTRAINT FK_Contract_team_id 
      		FOREIGN KEY (team_id) REFERENCES  Team(id) ON UPDATE CASCADE ON DELETE CASCADE,
  		CONSTRAINT FK_Contract_player_id 
      		FOREIGN KEY (player_id) REFERENCES Player(id) ON UPDATE CASCADE ON DELETE CASCADE,
      		
   	start_date 	VARCHAR(50) 			NOT NULL,
   	end_date	VARCHAR(50)				NOT NULL

);


CREATE TABLE CallUp (
	id              INT  IDENTITY(1,1)  CONSTRAINT PK_CallUp_id   PRIMARY KEY,
);


CREATE TABLE CallUp_Player (
	callUp_id INT,
  	player_id INT,
  		CONSTRAINT PK_CallUp_Player_id PRIMARY KEY (callUp_id, player_id),
  		CONSTRAINT FK_CallUp_Player_callUp_id 
      		FOREIGN KEY (callUp_id) REFERENCES  CallUp(id) ON UPDATE CASCADE ON DELETE CASCADE,
  		CONSTRAINT FK_CallUp_Player_player_id 
      		FOREIGN KEY (player_id) REFERENCES Player(id) ON UPDATE CASCADE ON DELETE CASCADE,
      		
   	type 	VARCHAR(50) 			NOT NULL,
);

CREATE TABLE Match (
		id              INT  IDENTITY(1,1)  CONSTRAINT PK_Match_id   PRIMARY KEY,
		stadium_id 		INT  				CONSTRAINT FK_Match_stadium_id REFERENCES Stadium(id) ON UPDATE CASCADE ON DELETE CASCADE,
		fixture_id		INT 				CONSTRAINT FK_Match_fixture_id REFERENCES Fixture(id) ON UPDATE CASCADE ON DELETE CASCADE,
		host_team_id	INT					CONSTRAINT FK_Match_host_team_id REFERENCES CallUp(id) ,
		away_team_id	INT					CONSTRAINT FK_Match_away_team_id REFERENCES CallUp(id) ,
		date 			DATE			NOT NULL,
		time			TIME			NOT NULL,
		disallowed_goals	INT 		NOT NULL,
		half_time_result	VARCHAR(50) NOT NULL,
		full_time_result	VARCHAR(50)	NOT NULL,
		state			VARCHAR(50)		NOT NULL
		);
	
CREATE TABLE Type (
		id              INT  IDENTITY(1,1)  CONSTRAINT PK_Type_id   PRIMARY KEY,
		name 			VARCHAR(50) 	NOT NULL,
);

CREATE TABLE MatchEvent (
		id              INT  IDENTITY(1,1)  CONSTRAINT PK_MatchEvent_id   PRIMARY KEY,
		event_type		INT					CONSTRAINT FK_MatchEvent_event_type_id REFERENCES Type(id) ON UPDATE CASCADE ON DELETE CASCADE NULL, 	
		player_id		INT  				CONSTRAINT FK_MatchEvent_player_id REFERENCES Player(id) ON UPDATE CASCADE ON DELETE CASCADE NULL,
		match_id		INT 				CONSTRAINT FK_MatchEvent_match_id REFERENCES Match(id) ON UPDATE CASCADE ON DELETE CASCADE,
		minutes 		VARCHAR(255)		NOT NULL,
		part 			INT 				NOT NULL

);
<<<<<<< HEAD:DOCS/database/script.sql
>>>>>>> feat-000-Gustavo
=======


CREATE VIEW vResults
AS
SELECT
	Team.name AS 'Equipa da Casa',
	
>>>>>>> feat-003-Cristiano-Views3:DOCS/Script.sql
