package SuperleagueCJG;

/**
 * @author CJG
 */

public class Player {

    /**
     * ID do Jogador
     */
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
     * Número de Partidas do Jogador
     */
    private int games;

    /**
     * Número de Cartões do Jogador
     */
    private int cards;

    /**
     * Número de Golos do Jogador
     */
    private int goals;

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
     * @param games Número de Partidas do Jogador
     * @param cards Número de Cartões do Jogador
     * @param goals Número de Golos do Jogador
     */
    public Player (int id, String name, String dateOfBirth, String nationality,
                   int shirtNumber, String position, int games, int cards, int goals) {
        this.setId(id);
        this.setName(name);
        this.setDateOfBirth(dateOfBirth);
        this.setNationality(nationality);
        this.setShirtNumber(shirtNumber);
        this.setPosition(position);
        this.setGames(games);
        this.setCards(cards);
        this.setGoals(goals);
    }

    /**
     * Método que permite obter o ID do Jogador
     * @return Retorna o ID do Jogador
     */
    public int getId() {
        return id;
    }

    /**
     * Método que permite definir o ID do Jogador
     * @param id ID do Jogador
     */
    public void setId(int id) {
        this.id = id;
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

    /**
     * Método que permite obter o Número de Partidas do Jogador
     * @return Retorna o Número de Partidas do Jogador
     */
    public int getGames() {
        return games;
    }

    /**
     * Método que permite definir o Número de Partidas do Jogador
     * @param games Número de Partidas do Jogador
     */
    public void setGames(int games) {
        this.games = games;
    }

    /**
     * Método que permite obter o Número de Cartões do Jogador
     * @return Retorna o Número de Cartões do Jogador
     */
    public int getCards() {
        return cards;
    }

    /**
     * Método que permite definir o Número de Cartões do Jogador
     * @param cards Número de Cartões do Jogador
     */
    public void setCards(int cards) {
        this.cards = cards;
    }

    /**
     * Método que permite obter o Número de Golos do Jogador
     * @return Retorna o Número de Golos do Jogador
     */
    public int getGoals() {
        return goals;
    }

    /**
     * Método que permite definir o Número de Golos do Jogador
     * @param goals Número de Golos do Jogador
     */
    public void setGoals(int goals) {
        this.goals = goals;
    }
}
