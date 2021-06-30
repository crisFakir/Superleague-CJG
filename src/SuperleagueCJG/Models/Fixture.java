package SuperleagueCJG.Models;

import SuperleagueCJG.Models.Match;

import java.util.List;

/**
 * @author CJG
 */

public class Fixture {

    /**
     * Equipas da Jornada
     */
    private List<Team> teams;

    /**
     * Partidas da Jornada
     */
    private List<Match> matches;

    /**
     * Método Construtor Vazio
     */
    public Fixture() {}

    /**
     *
     * Método que permite criar uma Jornada
     *
     * @param teams Equipas da Jornada
     * @param matches Partidas da Jornada
     */
    public Fixture (List<Team> teams, List<Match> matches) {}

    /**
     * Método que permite obter as Equipas da Jornada
     * @return Retorna as Equipas da Jornada
     */
    public List<Team> getTeams() {
        return teams;
    }

    /**
     * Método que permite definir as Equipas da Jornada
     * @param teams Equipas da Jornada
     */
    public void setTeams(List<Team> teams) {
        this.teams = teams;
    }

    /**
     * Método que permite obter as Partidas da Jornada
     * @return Retorna as Partidas da Jornada
     */
    public List<Match> getMatches() {
        return matches;
    }

    /**
     * Método que permite definir as Partidas da Jornada
     * @param matches Partidas da Jornada
     */
    public void setMatches(List<Match> matches) {
        this.matches = matches;
    }
}
