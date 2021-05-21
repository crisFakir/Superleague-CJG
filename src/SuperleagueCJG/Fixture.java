package SuperleagueCJG;

/**
 * @author CJG
 */

public class Fixture {

    /**
     * Equipas da Jornada
     */
    private String teams;

    /**
     * Partidas da Jornada
     */
    private String matches;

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
    public Fixture (String teams, String matches) {}

    /**
     * Método que permite obter as Equipas da Jornada
     * @return Retorna as Equipas da Jornada
     */
    public String getTeams() {
        return teams;
    }

    /**
     * Método que permite definir as Equipas da Jornada
     * @param teams Equipas da Jornada
     */
    public void setTeams(String teams) {
        this.teams = teams;
    }

    /**
     * Método que permite obter as Partidas da Jornada
     * @return Retorna as Partidas da Jornada
     */
    public String getMatches() {
        return matches;
    }

    /**
     * Método que permite definir as Partidas da Jornada
     * @param matches Partidas da Jornada
     */
    public void setMatches(String matches) {
        this.matches = matches;
    }
}
