package SuperleagueCJG.Models;

/**
 * @author CJG
 */

public class Address {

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
    public Address () {};

    /**
     *
     * Método que permite criar uma Morada
     *
     * @param streetName Nome da Rua
     * @param number Número da Porta
     * @param postalCode Código Postal
     * @param city Cidade
     * @param country País
     */
    public Address (String streetName, int number, String postalCode, String city, String country) {
        this.setStreetName(streetName);
        this.setNumber(number);
        this.setPostalCode(postalCode);
        this.setCity(city);
        this.setCountry(country);
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
