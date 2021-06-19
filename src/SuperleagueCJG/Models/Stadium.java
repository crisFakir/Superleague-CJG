package SuperleagueCJG.Models;

/**
 * @author CJG
 */

public class Stadium {

    /**
     * ID do Estádio
     */
    private int id;

    /**
     * Nome do Estádio
     */
    private String name;

     /**
     * Nome da Rua
     */
    private String streetName;

    /**
     * Número da Porta
     */
    private int number;

    /**
     * Código Postal
     */
    private String postalCode;

    /**
     * Cidade
     */
    private String city;

    /**
     * País
     */
    private String country;

    /**
     * Método Construtor Vazio
     */
    public Stadium () {};

    /**
     *
     * Método que permite criar um Estádio
     *
     * @param id ID do Estádio
     * @param name Nome do Estádio
     * @param streetName Rua do Estádio
     * @param number Número de Porta do Estádio
     * @param postalCode Código Postal do Estádio
     * @param city Cidade do Estádio
     * @param country País do Estádio
     */

    public Stadium(int id, String name, String streetName, int number, String postalCode, String city, String country) {
        this.id = id;
        this.name = name;
        this.streetName = streetName;
        this.number = number;
        this.postalCode = postalCode;
        this.city = city;
        this.country = country;
    }

    /**
     * Método que permite obter o ID do Estádio
     * @return Retorna o ID do Estádio
     */
    public int getId() {
        return id;
    }

    /**
     * Método que permite definir o ID do Estádio
     * @param id ID do Estádio
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Método que permite obter o Nome do Estádio
     * @return Retorna o Nome do Estádio
     */
    public String getName() {
        return name;
    }

    /**
     * Método que permite definir o Nome do Estádio
     * @param name Nome do Estádio
     */
    public void setName(String name) {
        this.name = name;
    }

       /**
     * Método que permite obter o Nome da Rua
     * @return Retorna o Nome da Rua
     */
    public String getStreetName() {
        return streetName;
    }

    /**
     * Método que permite definir o Nome da Rua
     * @param streetName Nome da Rua
     */
    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    /**
     * Método que permite obter o Número da Porta
     * @return Retorna o Número da Porta
     */
    public int getNumber() {
        return number;
    }

    /**
     * Método que permite definir o Número da Porta
     * @param number Número da Porta
     */
    public void setNumber(int number) {
        this.number = number;
    }

    /**
     * Método que permite obter o Código Postal
     * @return Retorna o Código Postal
     */
    public String getPostalCode() {
        return postalCode;
    }

    /**
     * Método que permite definir o Código Postal
     * @param postalCode Código Postal
     */
    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    /**
     * Método que permite obter a Cidade
     * @return Retorna a Cidade
     */
    public String getCity() {
        return city;
    }

    /**
     * Método que permite definir a Cidade
     * @param city Cidade
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Método que permite obter o País
     * @return Retorna o País
     */
    public String getCountry() {
        return country;
    }

    /**
     * Método que permite definir o País
     * @param country País
     */
    public void setCountry(String country) {
        this.country = country;
    }

  
}

