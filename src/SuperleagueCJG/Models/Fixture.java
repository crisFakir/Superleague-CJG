package SuperleagueCJG.Models;


import java.util.List;

/**
 * @author CJG
 */

public class Fixture {


    /**
     * Partidas da Jornada
     */
    private int number;

    /**
     * Método Construtor Vazio
     */
    public Fixture() {}

    public Fixture( int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
}
