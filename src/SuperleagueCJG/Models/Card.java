package SuperleagueCJG.Models;

/**
 * @author CJG
 */

public class Card {

    /**
     * ID do Cartão
     */
    private int id;

    /**
     * Minuto do Cartão
     */
    private int minute;

    /**
     * Jogador Admoestado com Cartão
     */
    private String Player;

    /**
     * Tipo de Cartão (Amarelo ou Vermelho)
     */
    private String type;

    /**
     * Método Construtor Vazio
     */
    public Card () {};

    /**
     *
     * Método que permite criar um Cartão
     *
     * @param id ID do Cartão
     * @param minute Minuto do Cartão
     * @param Player Jogador Admoestado com Cartão
     * @param type Tipo de Cartão
     */
    public Card (int id, int minute, String Player, String type) {
        this.setId(id);
        this.setMinute(minute);
        this.setPlayer(Player);
        this.setType(type);
    }

    /**
     * Método que permite obter o ID do Cartão
     * @return Retorna o ID do Cartão
     */
    public int getId() {
        return id;
    }

    /**
     * Método que permite definir o ID do Cartão
     * @param id ID do Cartão
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Método que permite obter o Minuto do Cartão
     * @return Retorna o Minuto do Cartão
     */
    public int getMinute() {
        return minute;
    }

    /**
     * Método que permite definir o Minuto do Cartão
     * @param minute Minuto do Cartão
     */
    public void setMinute(int minute) {
        this.minute = minute;
    }

    /**
     * Método que permite obter o Jogador Admoestado com Cartão
     * @return Retorna o Jogador Admoestado com Cartão
     */
    public String getPlayer() {
        return Player;
    }

    /**
     * Método que permite definir o Jogador Admoestado com Cartão
     * @param player Jogador Admoestado com Cartão
     */
    public void setPlayer(String player) {
        this.Player = player;
    }

    /**
     * Método que permite obter o Tipo de Cartão
     * @return Retorna o Tipo de Cartão
     */
    public String getType() {
        return type;
    }

    /**
     * Método que permite definir o Tipo de Cartão
     * @param type Tipo de Cartão
     */
    public void setType(String type) {
        this.type = type;
    }
}
