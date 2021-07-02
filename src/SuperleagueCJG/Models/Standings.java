package SuperleagueCJG.Models;

/**
 * @author CJG
 */

public class Standings {

    /**
     * Classificação da Liga
     */
    private String [][] standings;

    /**
     * Método Construtor Vazio
     */
    public Standings () {}

    /**
     *
     * Método que permite criar a Classificação da Liga
     *
     * @param standings Classificação da Liga
     */
    public Standings (String [] [] standings) {};


    /**
     * Método que permite obter a Classificação da Liga
     * @return Retorna a Classificação da Liga
     */
    public String[][] getStandings() {
        return standings;
    }

    /**
     * Método que permite definir a Classificação da Liga
     * @param standings Classificação da Liga
     */
    public void setStandings(String[][] standings) {
        this.standings = standings;
    }
}
