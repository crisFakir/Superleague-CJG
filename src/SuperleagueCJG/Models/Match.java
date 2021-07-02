package SuperleagueCJG.Models;

import java.util.List;

/**
 * @author CJG
 */

public class Match {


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
    private Stadium Stadium;

    /**
     * Equipa Visitada
     */
    private Team hostTeam;

    /**
     * Equipa Visitante
     */
    private Team awayTeam;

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
     * Eventos da Partida
     */
    private List<MatchEvent> events;

    /**
     * Método Construtor Vazio
     */
    public Match () {};

    /**
     *
     * Método que permite criar uma Partida
     * @param date Data da Partida
     * @param time Hora da Partida
     * @param stadium Estádio da Partida
     * @param hostTeam Equipa Visitada
     * @param awayTeam Equipa Visitante
     * @param substitutions Substituições Efetuadas
     * @param disallowedGoals Golos Anulados
     * @param halfTimeResult Resultado ao Intervalo
     * @param fullTimeResult Resultado Final
     * @param state Estado da Partida
     * @param events Eventos da Partida
     */

    public Match(String date, String time, Stadium stadium, Team hostTeam, Team awayTeam, int substitutions, int disallowedGoals,
                 String halfTimeResult, String fullTimeResult, String state, List<MatchEvent> events) {
        this.date = date;
        this.time = time;
        Stadium = stadium;
        this.hostTeam = hostTeam;
        this.awayTeam = awayTeam;
        this.substitutions = substitutions;
        this.disallowedGoals = disallowedGoals;
        this.halfTimeResult = halfTimeResult;
        this.fullTimeResult = fullTimeResult;
        this.state = state;
        this.events = events;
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
    public Stadium getStadium() {
        return Stadium;
    }

    /**
     * Método que permite definir o Estádio da Partida
     * @param Stadium Estádio da Partida
     */
    public void setStadium(Stadium Stadium) {
        this.Stadium = Stadium;
    }

    /**
     * Método que permite obter a Equipa Visitada
     * @return Retorna a Equipa Visitada
     */
    public Team getHostTeam() {
        return hostTeam;
    }

    /**
     * Método que permite definir a Equipa Visitada
     * @param hostTeam Equipa Visitada
     */
    public void setHostTeam(Team hostTeam) {
        this.hostTeam = hostTeam;
    }

    /**
     * Método que permite obter a Equipa Visitante
     * @return Retorna a Equipa Visitante
     */
    public Team getAwayTeam() {
        return awayTeam;
    }

    /**
     * Método que permite definir a Equipa Visitante
     * @param awayTeam Equipa Visitante
     */
    public void setAwayTeam(Team awayTeam) {
        this.awayTeam = awayTeam;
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

    /**
     * Método que permite obter os Eventos da Partida
     * @return Retorna os Eventos da Partida
     */
    public List<MatchEvent> getEvents() {
        return events;
    }

    /**
     * Método que permite definir os Eventos da Partida
     * @param events  Eventos da Partida
     */
    public void setEvents(List<MatchEvent> events) {
        this.events = events;
    }
}
