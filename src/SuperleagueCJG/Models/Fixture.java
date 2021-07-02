package SuperleagueCJG.Models;


import java.util.List;

/**
 * @author CJG
 */

public class Fixture {

    private int id;

    /**
     * Partidas da Jornada
     */
    private int number;

    /**
     * Método Construtor Vazio
     */
    public Fixture() {}

    public Fixture( int id, int number) {
        this.id = id;
        this.number = number;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
}
