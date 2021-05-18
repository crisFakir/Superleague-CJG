package SuperleagueCJG;

/**
 * @author CJG
 */
public class Team {

    /**
     * ID da Equipa
     */
    private String id;

    /**
     * Nome da Equipa
     */
    private String name;

    /**
     * Plantel da Equipa
     */
    private String roster;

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
     * @param roster Plantel da Equipa
     * @param manager Treinador da Equipa
     * @param leaguePosition Posição da Equipa na Liga
     */
    public Team (String id, String name, String roster, String manager, String leaguePosition){}

    /**
     * Método que permite obter o ID da Equipa
     * @return Retorna o ID da Equipa
     */
    public String getId() {
        return id;
    }

    /**
     * Método que permite definir o ID da Equipa
     * @param id ID da equipa
     */
    public void setId(String id) {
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
    public String getRoster() {
        return roster;
    }

    /**
     * Método que permite definor o Plantel da Equipa
     * @param roster Plantel da Equipa
     */
    public void setRoster(String roster) {
        this.roster = roster;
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