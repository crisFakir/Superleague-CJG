package SuperleagueCJG.Models;


import java.util.List;

/**
 * @author CJG
 */

public class Fixture {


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
        this.number = number;
    }

    /**
     * Método que permite obter o Número da Jornada
     * @return Retorna o Número da Jornada
     */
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
