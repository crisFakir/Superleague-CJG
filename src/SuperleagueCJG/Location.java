package SuperleagueCJG;

/**
 * @author CJG
 */

public class Location {

    /**
     * ID do Local
     */
    private int id;

    /**
     * Nome do Estádio
     */
    private String stadium;

    /**
     * Método Construtor Vazio
     */
    public Location () {};

    /**
     *
     * Método que permite criar um Local
     *
     * @param id ID do Local
     * @param stadium Nome do Estádio
     */
    public Location (int id, String stadium) {
        this.setId(id);
        this.setStadium(stadium);
    }

    /**
     * Método que permite obter o ID do Local
     * @return Retorna o ID do Local
     */
    public int getId() {
        return id;
    }

    /**
     * Método que permite definir o ID do Local
     * @param id ID do Local
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Método que permite obter o Nome do Estádio
     * @return Retorna o Nome do Estádio
     */
    public String getStadium() {
        return stadium;
    }

    /**
     * Método que permite definir o Nome do Estádio
     * @param stadium Nome do Estádio
     */
    public void setStadium(String stadium) {
        this.stadium = stadium;
    }
}
