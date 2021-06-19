package SuperleagueCJG.Models;

/**
 * @author CJG
 */

public class MatchEvent {

    /**
     * ID do Evento
     */
    private int id;

    /**
     * Jogador
     */
    private String Player;

    /**
     * Tipo de Evento (Golo, Cartão, Substituição)
     */
    private String type;

    /**
     * Método Construtor Vazio
     */
    public MatchEvent () {}

    /**
     *
     * Método que permite criar um Evento
     *
     * @param id ID do Evento
     * @param Player Jogador
     * @param type Tipo de Evento (Golo, Cartão, Substituição)
     */
    public MatchEvent (int id, String Player, String type) {
        this.setId(id);
        this.setPlayer(Player);
        this.setType(type);
    }

    /**
     * Método que permite obter o ID do Evento
     * @return Retorna o ID do Evento
     */
    public int getId() {
        return id;
    }

    /**
     * Método que permite definir o ID do Evento
     * @param id ID do Evento
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Método que permite obter o Jogador
     * @return Retorna o Jogador
     */
    public String getPlayer() {
        return Player;
    }

    /**
     * Método que permite definir o Jogador
     * @param player Jogador
     */
    public void setPlayer(String player) {
        Player = player;
    }

    /**
     * Método que permite obter o Tipo de Evento (Golo, Cartão, Substituição)
     * @return Retorna o Tipo de Evento (Golo, Cartão, Substituição)
     */
    public String getType() {
        return type;
    }

    /**
     * Método que permite definir o Tipo de Evento (Golo, Cartão, Substituição)
     * @param type Tipo de Evento (Golo, Cartão, Substituição)
     */
    public void setType(String type) {
        this.type = type;
    }
}
