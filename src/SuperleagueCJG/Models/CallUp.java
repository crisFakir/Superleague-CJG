package SuperleagueCJG.Models;

import SuperleagueCJG.Models.*;

import java.util.List;

public class CallUp {

    /**
     * Equipa
     */
    private Team team;

    /**
     * Partida
     */
    private Match match;

    /**
     * Lista de Jogadores Convocados
     */
    private List<Player> players;

    /**
     * Tipo: Titulares ou Suplentes
     */
    private String type;

    /**
     *
     * Método que permite criar uma Convocatória
     *
     * @param team Equipa
     * @param match Partida
     * @param players Lista de Jogadores Convocados
     * @param type Tipo : Titulares ou Suplentes
     */
    public CallUp(Team team, Match match, List<Player> players, String type) {
        this.team = team;
        this.match = match;
        this.players = players;
        this.type = type;
    }

    /**
     * Método que permite obter uma Equipa
     * @return Retorna a Equipa
     */
    public Team getTeam() {
        return team;
    }

    /**
     * Método que permite definir uma Equipa
     * @param team Equipa
     */
    public void setTeam(Team team) {
        this.team = team;
    }

    /**
     * Método que permite obter uma Partida
     * @return Retorna a Partida
     */
    public Match getMatch() {
        return match;
    }

    /**
     * Método que permite definir uma Partida
     * @param match
     */
    public void setMatch(Match match) {
        this.match = match;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
