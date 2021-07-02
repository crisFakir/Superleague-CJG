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
    - gamesNumber - Numero de jogos

### Standings - Classificação
    - teams - Equipas

### Fixture - Jornada
    - id 
    - number  
    - teams - Equipas

### Match - Jogo
    - id - Identificador
    - date - data
    - time - hora
    - Stadium - Estadio
    - hostTeam  - ArrayList com os
    - awayTeam - id da equipa de fora 
    - disallowedGoals
    - halfTimeResult
    - fullTimeResult
    - state (Starting Soon (can`t edit), On Going (can edit) , Finished (can`t edit))
    - events - Array que vai guardar os eventos relativos ao jogo (Guardar no Jogo????)

###   - Convocados
    - 11 inicial - ArrayList players
    - supentes
    - equipa

### MatchEvent - Evento do Jogo
    - id - Identificador
    - Player 
    - minutes - Minutos de jogo

### Substitution extends MatchEvent
    - id - Identificador
    - playerIn

### Card extends MatchEvent
    - id - Identificador
    - type - Amarelo ou Vermelho 

### Goals extends MatchEvent
    - id - Identificador

### Autogoal 

### Stadium - Estadio
    - id - Identificador
    - name - Nome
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
    - cardDAOS (pode ser calculado)
    - goals (pode ser calculado)

## Database



Colocar link com cordenadas

## Issues

[X] Perguntar ao stor de TBD onde colocar a cidade e o pais (estadio ou localizaçao?)


## Implementations

- [X] Players Create / List / Edit 
- [] Teams Create / List / Edit 
- [] Match Create / List / Update 
- [] Stadings List 
- [] Best Players / Goals





