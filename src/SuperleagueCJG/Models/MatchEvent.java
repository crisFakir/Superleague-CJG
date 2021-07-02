package SuperleagueCJG.Models;

/**
 * @author CJG
 */

public class MatchEvent {

    private int id;

    /**
     * Jogador
     */
    private Player player;

    /**
     * Partida
     */
    private Match match;

    /**
     * Minuto do Evento (Golo, Cartão, Substituição)
     */
    private String minutes;

    /**
     * Tipo de Evento (Golo, Cartão, Substituição)
     */
    private String type;

    /**
     * Parte associada ao evento (1ª ou 2ª parte)
     */
    private int part;

    /**
     *
     * Método que permite obter o Evento
     *
     * @param player Jogador
     * @param match Partida
     * @param minutes Minuto do Evento (Golo, Cartão, Substituição)
     * @param type Tipo de Evento (Golo, Cartão, Substituição)
     * @param part Parte associada ao evento (1ª ou 2ª parte)
     */
    public MatchEvent(int id , Player player, Match match, String minutes, String type, int part) {
        this.id = id;
        this.player = player;
        this.match = match;
        this.minutes = minutes;
        this.type = type;
        this.part = part;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    /**
     * Método que permite obter o Jogador
     * @return Retorna o Jogador
     */
    public Player getPlayer() {
        return this.player;
    }

    /**
     * Método que permite definir o Jogador
     * @param player Jogador
     */
    public void setPlayer(Player player) {
        this.player = player;
    }

    /**
     * Método que permite obter a Partida
     * @return Retorna a Partida
     */
    public Match getMatch() {
        return match;
    }

    /**
     * Método que permite definir a Partida
     * @param match Partida
     */
    public void setMatch(Match match) {
        this.match = match;
    }

    /**
     * Método que permite obter o Minuto do Evento (Golo, Cartão, Substituição)
     * @return Retorna o Minuto do Evento (Golo, Cartão, Substituição)
     */
    public String getMinutes() {
        return minutes;
    }

    /**
     * Método que permite definir o Minuto do Evento (Golo, Cartão, Substituição)
     * @param minutes Minuto do Evento (Golo, Cartão, Substituição)
     */
    public void setMinutes(String minutes) {
        this.minutes = minutes;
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

    /**
     * Método que permite obter a Parte associada ao evento (1ª ou 2ª parte)
     * @return Retorna a Parte associada ao evento (1ª ou 2ª parte)
     */
    public int getPart() {
        return part;
    }

    /**
     * Método que permite definir a Parte associada ao evento (1ª ou 2ª parte)
     * @param part Parte associada ao evento (1ª ou 2ª parte)
     */
    public void setPart(int part) {
        this.part = part;
    }
}
