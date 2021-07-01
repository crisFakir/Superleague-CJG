package SuperleagueCJG.Models;

/**
 * @author CJG
 */

public class MatchEvent {

    /**
     * Jogador
     */
    private String Player;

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
    private MatchEventType type;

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
    public MatchEvent(String player, Match match, String minutes, MatchEventType type, int part) {
        Player = player;
        this.match = match;
        this.minutes = minutes;
        this.type = type;
        this.part = part;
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
    public MatchEventType getType() {
        return type;
    }

    /**
     * Método que permite definir o Tipo de Evento (Golo, Cartão, Substituição)
     * @param type Tipo de Evento (Golo, Cartão, Substituição)
     */
    public void setType(MatchEventType type) {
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
