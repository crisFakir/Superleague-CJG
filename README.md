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

### Standings - Classificação
    - teams - Equipas
    

### Day Match Schedule - Jornada

### Match - Jogo
    - id - Identificador
    - date - data
    - time - hora
    - Location - Localização
    - hostTeam - Equipa da casa
    - awayTeam - Equipa de fora 
    - goals
    - cards
    - substitutions
    - disallowedGoals
    - halfTimeResult
    - fullTimeResult

### Substitution
    - 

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
    - city - cidade
    - country - Pais
    - address - Morada

### Adress - Morada
    - 
    

### Player - Jogador
    - id - Identificador
    - name - Nome
    - dateOfBirth - Data de nascimento
    - nationality - Nacionalidade
    - shirtNumber - Numero da camisola
    - position - Posição
    - games
    - cards
    - goals

## Issues
    - Perguntar ao stor de TBD onde colocar a cidade e o pais (estadio ou localizaçao?)



