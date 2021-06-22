CREATE FUNCTION getPlayersNumber()
RETURNS int
AS
BEGIN
	DECLARE @result INT = 0;

    SET @result = (SELECT COUNT(*) FROM Player);


	RETURN @result;
END;

exec getPlayersNumber



Create function getPlayersEvents(@PlayerID INT)
returns int
as
begin
DECLARE @result int;  
select
	@result = count(MatchEvent.id)
FROM MatchEvent 
	INNER JOIN Player ON MatchEvent.player_id  = Player.id
where MatchEvent.player_id  = @PlayerID


	     IF (@result IS NULL)   
        SET @result = 0;  
    RETURN @result; 
end;




