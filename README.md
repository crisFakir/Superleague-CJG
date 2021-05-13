# Superleague-CJG
DIAS Project

## Classes

### Team - Clube
    - id - Identificador
    - name - Nome da equipa
    - roster - Plantel
    - Stadium - Estadio
    - manager - Treinador
    - leaguePosition - Posição na liga

### SuperLeague - Super Liga
    - teams - Equipas
    - standings - Classificações
    - gamesNumber - Numero de jogos

### Standing - Classificação
    - teams - Equipas


### Fixture - Jornada
    - matches - Jogos
    - teams - Equipas

### Match - Jogo
    - id - Identificador
    - date - data
    - time - hora
    - Location - Localização
    - hostTeam - Equipa da casa
    - awayTeam - Equipa de fora 
    - hostTeamGoals
    - cards
    - substitutions
    - disallowedGoals
    - halfTimeResult
    - fullTimeResult
    - state (Starting Soon (can`t edit), On Going (can edit) , Finished (can`t edit))
    
### Substitution
    - minutes - Minutos
    - playerOut - Jogador substituido
    - playerIn - Jogador substituto


### Card
    - id - Identificador
    - minutes - Minutos
    - Player - Jogador
    - type 

### Goals
    - id - Identificador
    - minutes - Minutos do jogo em que o golo foi marcado
    - Player - Jogador que marcou o golo

### Location - Localização
    - id - Identificador
    - Stadium - Estadio
    
### Stadium - Estadio
    - id - Identificador
    - name - Nome
    - hostTeam - Equipa da casa
    - address - Morada

### Adress - Morada
    - streetName - Nome da rua
    - number - Numero
    - postalCode - Codigo postal
    - city - cidade
    - country - pais

### Player - Jogador
    - id - Identificador
    - name - Nome
    - dateOfBirth - Data de nascimento
    - nationality - Nacionalidade
    - shirtNumber - Numero da camisola
    - position - Posição
    - games (pode ser calculado, criar tabela de historico)
    - cards (pode ser calculado)
    - goals (pode ser calculado)

## Issues
    - Perguntar ao stor de TBD onde colocar a cidade e o pais (estadio ou localizaçao?)



