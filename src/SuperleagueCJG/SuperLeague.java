package SuperleagueCJG;

/**
 * @author CJG
 */

public class SuperLeague {

    /**
     * Equipas
     */
    private String teams;

    /**
     * Classificação da Liga
     */
    private String [][] standings;

    /**
     * Número de Partidas
     */
    private int gamesNumber;

    /**
     * Método Construtor Vazio
     */
    public SuperLeague() {}

    /**
     *
     * Método que permite criar uma Liga
     *
     * @param teams Equipas da SuperLiga
     * @param standings Classificação da SuperLiga
     * @param gamesNumber Número de Partidas da SuperLiga
     */
    public SuperLeague (String teams, String [] [] standings, int gamesNumber) {
        this.setTeams(teams);
        this.setStandings(standings);
        this.setGamesNumber(gamesNumber);
    }

    /**
     * Método que permite obter as Equipas da SuperLiga
     * @return Retorna as Equipas da SuperLiga
     */
    public String getTeams() {
        return teams;
    }

    /**
     * Método que permite definir as Equipas da SuperLiga
     * @param teams Equipas da SuperLiga
     */
    public void setTeams(String teams) {
        this.teams = teams;
    }

    /**
     * Método que permite obter a Classificação da SuperLiga
     * @return Retorna a Classificação da SuperLiga
     */
    public String[][] getStandings() {
        return standings;
    }

    /**
     * Método que permite definir a Classificação da SuperLiga
     * @param standings Classificação da SuperLiga
     */
    public void setStandings(String[][] standings) {
        this.standings = standings;
    }

    /**
     * Método que permite obter o Número de Partidas da SuperLiga
     * @return Retorna o Número de Partidas da SuperLiga
     */
    public int getGamesNumber() {
        return gamesNumber;
    }

    /**
     * Método que permite definir o Número de Partidas da SuperLiga
     * @param gamesNumber Número de Partidas da SuperLiga
     */
    public void setGamesNumber(int gamesNumber) {
        this.gamesNumber = gamesNumber;
    }
}
