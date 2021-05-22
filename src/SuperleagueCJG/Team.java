package SuperleagueCJG;

import java.util.ArrayList;

/**
 * @author CJG
 */

public class Team {

    /**
     * ID da Equipa
     */
    private int id;

    /**
     * Nome da Equipa
     */
    private String name;

    /**
     * Plantel da Equipa
     */

    private ArrayList<Player> squad;

    /**
     * Estádio da Equipa
     */
    private Stadium stadium;

    /**
     * Treinador da Equipa
     */
    private String manager;

    /**
     * Posição da Equipa na Liga
     */
    private String leaguePosition;

    /**
     * Método Construtor Vazio
     */
    public Team() {
    }

    /**
     *
     * Método que permite criar uma Equipa
     *
     * @param id ID da Equipa
     * @param name Nome da Equipa
     * @param squad Plantel da Equipa
     * @param stadium Estádio da Equipa
     * @param manager Treinador da Equipa
     * @param leaguePosition Posição da Equipa na Liga
     */

    public Team (int id, String name, ArrayList<Player> squad, Stadium stadium, String manager, String leaguePosition){
        this.setId(id);
        this.setName(name);
        this.setSquad(squad);
        this.setStadium(stadium);
        this.setManager(manager);
        this.setLeaguePosition(leaguePosition);
    }

    /**
     * Método que permite obter o ID da Equipa
     * @return Retorna o ID da Equipa
     */
    public int getId() {
        return id;
    }

    /**
     * Método que permite definir o ID da Equipa
     * @param id ID da equipa
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Método que permite obter o Nome da Equipa
     * @return Retorna o Nome da Equipa
     */
    public String getName() {
        return name;
    }

    /**
     * Método que permite definir o Nome da Equipa
     * @param name Nome da Equipa
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Método que permite obter o Plantel da Equipa
     * @return Retorna o Plantel da Equipa
     */
    public ArrayList<Player>  getSquad() {
        return squad;
    }

    /**
     * Método que permite definor o Plantel da Equipa
     * @param squad Plantel da Equipa
     */
    public void setSquad(ArrayList<Player>  squad) {
        this.squad = squad;
    }

    /**
     * Método que permite obter o Nome do Estádio
     * @return Retorna o Nome do Estádio
     */
    public Stadium getStadium() {
        return this.stadium;
    }

    /**
     * Método que permite definir o Nome do Estádio
     * @param stadium Nome do Estádio
     */
    public void setStadium(Stadium stadium) {
        this.stadium = stadium;
    }

    /**
     * Método que permite obter o Treinador da Equipa
     * @return Retorna o Treinador da Equipa
     */
    public String getManager() {
        return manager;
    }

    /**
     * Método que permite definir o Treinador da Equipa
     * @param manager Treinador da Equipa
     */
    public void setManager(String manager) {
        this.manager = manager;
    }

    /**
     * Método que permite obter a Posição da Equipa na Liga
     * @return Retorna a Posição da Equipa na Liga
     */
    public String getLeaguePosition() {
        return leaguePosition;
    }

    /**
     * Método que permite definir a Posição da Equipa na Liga
     * @param leaguePosition Posição da Equipa na Liga
     */
    public void setLeaguePosition(String leaguePosition) {
        this.leaguePosition = leaguePosition;
    }

}