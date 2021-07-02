package SuperleagueCJG.Models;


import java.util.List;

/**
 * @author CJG
 */

public class Fixture {

    private int id;

    /**
     * Número da Jornada
     */
    private int number;

    /**
     * Método Construtor Vazio
     */
    public Fixture() {}

    /**
     * Método que permite criar uma Jornada
     * @param number Número da Jornada
     */
    public Fixture( int number) {
    public Fixture( int id, int number) {
        this.id = id;
        this.number = number;
    }

    /**
     * Método que permite obter o Número da Jornada
     * @return Retorna o Número da Jornada
     */
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumber() {
        return number;
    }

    /**
     * Método que permite definir o Número da Jornada
     * @param number Número da Jornada
     */
    public void setNumber(int number) {
        this.number = number;
    }
}
