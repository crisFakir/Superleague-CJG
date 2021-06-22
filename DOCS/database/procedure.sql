-- Procedimento para inserir Jogadores
CREATE PROCEDURE insertPlayer
	@name 			VARCHAR(50),
	@date_of_birth  VARCHAR(50),
	@nationality	VARCHAR(50),
	@shirt_number 	INT		,
	@position		VARCHAR(50)
AS
BEGIN
INSERT Into Player
    (name, date_of_birth, nationality, shirt_number, position)
VALUES
    (@name, @date_of_birth, @nationality, @shirt_number, @position)
END


-- Procedimento para inserir Eventos de um jogo
CREATE PROCEDURE insertMatchEvent
		@event_type		INT					, 	
		@player_id		INT  				,
		@match_id		INT 				,
		@minutes 		VARCHAR(255)		,
		@part 			INT 				
AS
BEGIN
INSERT Into MatchEvent
    (event_type	, 	player_id	,match_id	,minutes ,part)
VALUES
    (@event_type, 	@player_id	,@match_id,@minutes, @par)
END


-- Procedimento que atualiza o estado do jogo
CREATE PROCEDURE updateMatchState
        @match_id INT,
		@state VARCHAR(50) 				
AS
BEGIN
UPDATE Match SET state=@state WHERE Match.id = @match_id
END




