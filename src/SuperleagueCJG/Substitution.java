package SuperleagueCJG;

/**
 * @author CJG
 */

public class Substitution {

    /**
     * Minuto da Substituição
     */
    private int minute;

    /**
     * Jogador Substituído
     */
    private String playerOut;

    /**
     * Jogador Substituto
     */
    private String playerIn;

    /**
     * Método Construtor Vazio
     */
    public Substitution() {};

    /**
     *
     * Método que permite criar uma Substituição
     *
     * @param minute Minuto da Substituição
     * @param playerOut Jogador Substituido
     * @param playerIn Jogador Substituto
     */
    public Substitution (int minute, String playerOut, String playerIn) {
        this.setMinute(minute);
        this.setPlayerOut(playerOut);
        this.setPlayerIn(playerIn);
    }

    /**
     * Método que permite obter o Minuto da Substituição
     * @return Retorna o Minuto da Substituição
     */
    public int getMinute() {
        return minute;
    }

    /**
     * Método que permite definir o Minuto da Substituição
     * @param minute Minuto da Substituição
     */
    public void setMinute(int minute) {
        this.minute = minute;
    }

    /**
     * Método que permite obter o Jogador Substituído
     * @return Retorna o Jogador Substituído
     */
    public String getPlayerOut() {
        return playerOut;
    }

    /**
     * Método que permite definir o Jogador Substituído
     * @param playerOut Jogador Substituído
     */
    public void setPlayerOut(String playerOut) {
        this.playerOut = playerOut;
    }

    /**
     * Método que permite obter o Jogador Substituto
     * @return Retorna o Jogador Substituto
     */
    public String getPlayerIn() {
        return playerIn;
    }

    /**
     * Método que permite definir o Jogador Substituto
     * @param playerIn Jogador Substituto
     */
    public void setPlayerIn(String playerIn) {
        this.playerIn = playerIn;
    }
}
