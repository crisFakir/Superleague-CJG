# Superleague-CJG
DIAS Project

## Classes

### Team - Clube
    - id - Identificador
    - name - Nome da equipa
    - squad - Plantel
    - Stadium - Estadio
    - manager - Treinador
    - points - Pontos

### SuperLeague - Super Liga
    - teams - Equipas
    - standings - Classificações
    - gamesNumber - Numero de jogos

### Standings - Classificação
    - teams - Equipas

### Fixture - Jornada
    - teams - Equipas

### Match - Jogo
    - id - Identificador
    - date - data
    - time - hora
    - Location - Localização
    - hostTeam - Equipa da casa
    - awayTeam - Equipa de fora 
    - substitutions
    - disallowedGoals
    - halfTimeResult
    - fullTimeResult
    - state (Starting Soon (can`t edit), On Going (can edit) , Finished (can`t edit))
    
    - events - Array que vai guardar os eventos relativos ao jogo



### MatchEvent - Evento do Jogo
    - id - Identificador
    - minutes - Minutos de jogo
    - type - Tipo do evento (golo, cartao, substituição) 

### Substitution
    - playerOut - Jogador substituido
    - playerIn - Jogador substituto


### Card
    - id - Identificador
    - Player - Jogador
    - type - Amarelo ou Vermelho 

### Goals
    - id - Identificador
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



