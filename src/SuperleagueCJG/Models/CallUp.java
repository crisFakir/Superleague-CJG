package SuperleagueCJG.Models;

import SuperleagueCJG.Match;

import java.util.List;

public class CallUp {

    private Team team;

    private Match macth;

    private List<Player> players;

    /**
     * Type: Titulares ou suplentes
     */
    private String type;


    public CallUp(Team team, Match macth, List<Player> players, String type) {
        this.team = team;
        this.macth = macth;
        this.players = players;
        this.type = type;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public Match getMacth() {
        return macth;
    }

    public void setMacth(Match macth) {
        this.macth = macth;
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
