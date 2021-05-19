package SuperleagueCJG;

/**
 * @author CGJ
 */

public class Goal {

    /**
     * ID do Golo
     */
    private int id;

    /**
     * Minuto do Golo
     */
    private int minute;

    /**
     * Nome do Jogador que Marcou Golo
     */
    private String player;

    /**
     * Método Construtor Vazio
     */
    public Goal () {};

    /**
     * Método que permite criar um Golo
     * @param id ID do Golo
     * @param minute Minuto do Golo
     * @param player Nome do Jogador que Marcou Golo
     */
    public Goal (int id, int minute, String player) {
        this.setId(id);
        this.setMinute(minute);
        this.setPlayer(player);
    }

    /**
     * Método que permite obter o ID do Golo
     * @return Retorna o ID do Golo
     */
    public int getId() {
        return id;
    }

    /**
     * Método que permite definir o ID do Golo
     * @param id ID do Golo
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Método que permite obter o Minuto do Golo
     * @return Retorna o Minuto do Golo
     */
    public int getMinute() {
        return minute;
    }

    /**
     * Método que permite definir o Minuto do Golo
     * @param minute Minuto do Golo
     */
    public void setMinute(int minute) {
        this.minute = minute;
    }

    /**
     * Método que permite obter o Nome do Jogador que Marcou Golo
     * @return Retorna o Nome do Jogador que Marcou Golo
     */
    public String getPlayer() {
        return player;
    }

    /**
     * Método que permite definir o Nome do Jogador que Marcou Golo
     * @param player Nome do Jogador que Marcou Golo
     */
    public void setPlayer(String player) {
        this.player = player;
    }
}

