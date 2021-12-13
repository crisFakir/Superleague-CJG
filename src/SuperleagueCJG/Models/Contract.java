package SuperleagueCJG.Models;

public class Contract {

    private int id;

    /**
     * ID da Equipa
     */
    private int teamId;

    /**
     * Id do Jogador
     */
    private int playerId;

    /**
     * Data de Início do Contrato
     */
    private String startDate;

    /**
     * Data de Fim do Contrato
     */
    private String endDate;

    /**
     * Método Construtor Vazio
     */
    public Contract () {};

    /**
     *
     * @param teamId ID da Equipa
     * @param playerId ID do Equipa
     * @param startDate Data de Início do Contrato
     * @param endDate Data de Fim do Contrato
     */
    public Contract (int id, int teamId, int playerId, String startDate, String endDate) {
        this.id = id;
        this.teamId = teamId;
        this.playerId = playerId;
        this.startDate = startDate;
        this.endDate = endDate;
    }


    /**
     * Método que permite obter o ID da Equipa
     * @return Retorna o ID da Equipa
     */
    public int getTeamId() {
        return teamId;
    }

    /**
     * Método que permite definir o ID da Equipa
     * @param teamId ID da Equipa
     */
    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    /**
     * Método que permite obter o ID do Jogador
     * @return Retorna o ID do Jogador
     */
    public int getPlayerId() {
        return playerId;
    }

    /**
     * Método que permite definir o ID do Jogador
     * @param playerId ID do Jogador
     */
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    /**
     * Método que permite obter a Data de Início do Contrato
     * @return Retorna a Data de Início do Contrato
     */
    public String getStartDate() {
        return startDate;
    }

    /**
     * Método que permite definir a Data de Início do Contrato
     * @param startDate Data de Início de Contrato
     *
     */
    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    /**
     * Método que permite obter a Data de Fim de Contrato
     * @return Retorna a Data de Fim de Contrato
     */
    public String getEndDate() {
        return endDate;
    }

    /**
     * Método que permite definir a Data de Fim de Contrato
     * @param endDate Data de Fim de Contrato
     */
    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


}
