package SuperleagueCJG.Models;

import SuperleagueCJG.Models.*;

/**
 * @author CJG
 */

public class MatchEvent {

    /**
     * Jogador
     */
    private String Player;

    /**
     * Partida associada
     */
    private Match match;

    /**
     * Tipo de Evento (Golo, Cartão, Substituição)
     */
    private String minutes;

    /**
     * Tipo de Evento (Golo, Cartão, Substituição)
     */
    private MatchEventType type;

    /**
     * Parte associada ao evento 1ª ou 2ª
     */
    private int part;

    public MatchEvent(String player, Match match, String minutes, MatchEventType type, int part) {
        Player = player;
        this.match = match;
        this.minutes = minutes;
        this.type = type;
        this.part = part;
    }

    public String getPlayer() {
        return Player;
    }

    public void setPlayer(String player) {
        Player = player;
    }

    public Match getMatch() {
        return match;
    }

    public void setMatch(Match match) {
        this.match = match;
    }

    public String getMinutes() {
        return minutes;
    }

    public void setMinutes(String minutes) {
        this.minutes = minutes;
    }

    public MatchEventType getType() {
        return type;
    }

    public void setType(MatchEventType type) {
        this.type = type;
    }

    public int getPart() {
        return part;
    }

    public void setPart(int part) {
        this.part = part;
    }
}
