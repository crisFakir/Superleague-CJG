package SuperleagueCJG;

/**
 * @author CJG
 */

public class Match {

    /**
     * ID da Partida
     */
    private int id;

    /**
     * Data da Partida
     */
    private String date;

    /**
     * Hora da Partida
     */
    private String time;

    /**
     * Estádio da Partida
     */
    private String Stadium;

    /**
     * Equipa Visitada
     */
    private String hostTeam;

    /**
     * Equipa Visitante
     */
    private String awayTeam;

    /**
     * Golos da Equipa Visitada
     */
    private int hostTeamGoals;

    /**
     * Golos da Equipa Visitante
     */
    private int awayTeamGoals;

    /**
     * Cartões Mostrados
     */
    private int cards;

    /**
     * Substituições Efetuadas
     */
    private int substitutions;

    /**
     * Golos Anulados
     */
    private int disallowedGoals;

    /**
     * Resultado ao Intervalo
     */
    private String halfTimeResult;

    /**
     * Resultado Final
     */
    private String fullTimeResult;

    /**
     * Estado da Partida (Starting Soon (can't edit) or Live (can edit) or Finished (can't edit))
     */
    private String state;

    /**
     * Método Construtor Vazio
     */
    public Match () {};

    /**
     *
     * Método que permite criar uma Partida
     *
     * @param id ID da Partida
     * @param date Data da Partida
     * @param time Hora da Partida
     * @param Stadium Estádio da Partida
     * @param hostTeam Equipa Visitada
     * @param awayTeam Equipa Visitante
     * @param hostTeamGoals Golos da Equipa Visitada
     * @param awayTeamGoals Golos da Equipa Visitante
     * @param cards Cartões Mostrados
     * @param substitutions Substituições Efetuadas
     * @param disallowedGoals Golos Anulados
     * @param halfTimeResult Resultado ao Intervalo
     * @param fullTimeResult Resultado Final
     * @param state Estado da Partida
     */
    public Match (int id, String date, String time, String Stadium, String hostTeam, String awayTeam,
                  int hostTeamGoals, int awayTeamGoals, int cards, int substitutions,
                  int disallowedGoals, String halfTimeResult, String fullTimeResult, String state) {
        this.setId(id);
        this.setDate(date);
        this.setTime(time);
        this.setStadium(Stadium);
        this.setHostTeam(hostTeam);
        this.setAwayTeam(awayTeam);
        this.setHostTeamGoals(hostTeamGoals);
        this.setAwayTeamGoals(awayTeamGoals);
        this.setCards(cards);
        this.setSubstitutions(substitutions);
        this.setDisallowedGoals(disallowedGoals);
        this.setHalfTimeResult(halfTimeResult);
        this.setFullTimeResult(halfTimeResult);
        this.setFullTimeResult(fullTimeResult);
        this.setState(state);
    };

    /**
     * Método que permite obter o ID da Partida
     * @return Retorna o ID da Partida
     */
    public int getId() {
        return id;
    }

    /**
     * Método que permite definir o ID da Partida
     * @param id ID da Partida
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Método que permite obter a Data da Partida
     * @return Retorna a Data da Partida
     */
    public String getDate() {
        return date;
    }

    /**
     * Método que permite definir a Data da Partida
     * @param date Data da Partida
     */
    public void setDate(String date) {
        this.date = date;
    }

    /**
     * Método que permite obter a Hora da Partida
     * @return Retorna a Hora da Partida
     */
    public String getTime() {
        return time;
    }

    /**
     * Método que permite definir a Hora da Partida
     * @param time Hora da Partida
     */
    public void setTime(String time) {
        this.time = time;
    }

    /**
     * Método que permite obter o Estádio da Partida
     * @return Retorna o Estádio da Partida
     */
    public String getStadium() {
        return Stadium;
    }

    /**
     * Método que permite definir o Estádio da Partida
     * @param Stadium Estádio da Partida
     */
    public void setStadium(String Stadium) {
        this.Stadium = Stadium;
    }

    /**
     * Método que permite obter a Equipa Visitada
     * @return Retorna a Equipa Visitada
     */
    public String getHostTeam() {
        return hostTeam;
    }

    /**
     * Método que permite definir a Equipa Visitada
     * @param hostTeam Equipa Visitada
     */
    public void setHostTeam(String hostTeam) {
        this.hostTeam = hostTeam;
    }

    /**
     * Método que permite obter a Equipa Visitante
     * @return Retorna a Equipa Visitante
     */
    public String getAwayTeam() {
        return awayTeam;
    }

    /**
     * Método que permite definir a Equipa Visitante
     * @param awayTeam Equipa Visitante
     */
    public void setAwayTeam(String awayTeam) {
        this.awayTeam = awayTeam;
    }

    /**
     * Método que permite obter os Golos da Equipa Visitada
     * @return Retorna os Golos da Equipa Visitada
     */
    public int getHostTeamGoals() {
        return hostTeamGoals;
    }

    /**
     * Método que permite definir os Golos da Equipa Visitada
     * @param hostTeamGoals Golos da Equipa Visitada
     */
    public void setHostTeamGoals(int hostTeamGoals) {
        this.hostTeamGoals = hostTeamGoals;
    }

    /**
     * Método que permite obter os Golos da Equipa Visitante
     * @return Retorna os Golos da Equipa Visitante
     */
    public int getAwayTeamGoals() {
        return awayTeamGoals;
    }

    /**
     * Método que permite definir os Golos da Equipa Visitante
     * @param awayTeamGoals Golos da Equipa Visitante
     */
    public void setAwayTeamGoals(int awayTeamGoals) {
        this.awayTeamGoals = awayTeamGoals;
    }

    /**
     * Método que permite obter os Cartões Mostrados
     * @return Retorna os Cartões Mostrados
     */
    public int getCards() {
        return cards;
    }

    /**
     * Método que permite definir os Cartões Mostrados
     * @param cards Cartões Mostrados
     */
    public void setCards(int cards) {
        this.cards = cards;
    }

    /**
     * Método que permite obter as Substituições Efetuadas
     * @return Retorna as Substituições Efetuadas
     */
    public int getSubstitutions() {
        return substitutions;
    }

    /**
     * Método que permite definir as Substituições Efetuadas
     * @param substitutions Substituições Efetuadas
     */
    public void setSubstitutions(int substitutions) {
        this.substitutions = substitutions;
    }

    /**
     * Método que permite obter os Golos Anulados
     * @return Retorna os Golos Anulados
     */
    public int getDisallowedGoals() {
        return disallowedGoals;
    }

    /**
     * Método que permite definir os Golos Anulados
     * @param disallowedGoals Golos Anulados
     */
    public void setDisallowedGoals(int disallowedGoals) {
        this.disallowedGoals = disallowedGoals;
    }

    /**
     * Método que permite obter o Resultado ao Intervalo
     * @return Retorna o Resultado ao Intervalo
     */
    public String getHalfTimeResult() {
        return halfTimeResult;
    }

    /**
     * Método que permite definir o Resultado ao Intervalo
     * @param halfTimeResult Resultado ao Intervalo
     */
    public void setHalfTimeResult(String halfTimeResult) {
        this.halfTimeResult = halfTimeResult;
    }

    /**
     * Método que permite obter o Resultado Final
     * @return Retorna o Resultado Final
     */
    public String getFullTimeResult() {
        return fullTimeResult;
    }

    /**
     * Método que permite definir o Resultado Final
     * @param fullTimeResult Resultado Final
     */
    public void setFullTimeResult(String fullTimeResult) {
        this.fullTimeResult = fullTimeResult;
    }

    /**
     * Método que permite obter o Estado da Partida
     * @return Retorna o Estado da Partida
     */
    public String getState() {
        return state;
    }

    /**
     * Método que permite definir o Estado da Partida
     * @param state Estado da Partida
     */
    public void setState(String state) {
        this.state = state;
    }
}
