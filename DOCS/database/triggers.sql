
CREATE TRIGGER PlayerTrigger
ON Player 
FOR INSERT
AS
PRINT 'Jogador criado'
ROLLBACK;

CREATE TRIGGER MatchTrigger
ON Match 
FOR INSERT
AS
PRINT 'Começou o Jogo'
ROLLBACK;

CREATE TRIGGER UpdateStadium
ON Stadium 
FOR UPDATE
AS
PRINT 'Estadio Atualizado'
ROLLBACK;