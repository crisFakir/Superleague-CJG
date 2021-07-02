package SuperleagueCJG.Models;

/**
 * @author CJG
 */

public class Player {

    private int id;

    /**
     * Nome do Jogador
     */
    private String name;

    /**
     * Data de Nascimento do Jogador
     */
    private String dateOfBirth;

    /**
     * Nacionalidade do Jogador
     */
    private String nationality;

    /**
     * Número da Camisola do Jogador
     */
    private int shirtNumber;

    /**
     * Posição do Jogador
     */
    private String position;


    /**
     * Método Construtor Vazio
     */
    public Player () {}

    /**
     *
     * Método que permite criar um Jogador
     *
     * @param id ID do Jogador
     * @param name Nome do Jogador
     * @param dateOfBirth Data de Nascimento do Jogador
     * @param nationality Nacionalidade do Jogador
     * @param shirtNumber Número da Camisola do Jogador
     * @param position Posição do Jogador
     */

    public Player (int id, String name, String dateOfBirth, String nationality,
                   int shirtNumber, String position) {
        this.setId(id);
        this.setName(name);
        this.setDateOfBirth(dateOfBirth);
        this.setNationality(nationality);
        this.setShirtNumber(shirtNumber);
        this.setPosition(position);
    }



    /**
     * Método que permite obter o Nome do Jogador
     * @return Retorna o Nome do Jogador
     */
    public String getName() {
        return name;
    }

    /**
     * Método que permite definir o Nome do Jogador
     * @param name Nome do Jogador
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Método que permite obter a Data de Nascimento do Jogador
     * @return Retorna a Data de Nascimento do Jogador
     */
    public String getDateOfBirth() {
        return dateOfBirth;
    }

    /**
     * Método que permite definir a Data de Nascimento do Jogador
     * @param dateOfBirth Data de Nascimento do Jogador
     */
    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    /**
     * Método que permite obter a Nacionalidade do Jogador
     * @return Retorna a Nacionalidade do Jogador
     */
    public String getNationality() {
        return nationality;
    }

    /**
     * Método que permite definir a Nacionalidade do Jogador
     * @param nationality Nacionalidade do Jogador
     */
    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    /**
     * Método que permite obter o Número da Camisola do Jogador
     * @return Retorna o Número da Camisola do Jogador
     */
    public int getShirtNumber() {
        return shirtNumber;
    }

    /**
     * Método que permite definir o Número da Camisola do Jogador
     * @param shirtNumber Número da Camisola do Jogador
     */
    public void setShirtNumber(int shirtNumber) {
        this.shirtNumber = shirtNumber;
    }

    /**
     * Método que permite obter a Posição do Jogador
     * @return Retorna a Posição do Jogador
     */
    public String getPosition() {
        return position;
    }

    /**
     * Método que permite definir a Posição do Jogador
     * @param position Posição do Jogador
     */
    public void setPosition(String position) {
        this.position = position;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}