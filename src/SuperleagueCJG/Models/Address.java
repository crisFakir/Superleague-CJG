package SuperleagueCJG.Models;

/**
 * @author CJG
 */

public class Address {

    private String streetName;

    private int number;

    private String postalCode;

    private String city;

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


    /**
     * Nome da Rua
     */
    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    /**
     * Número da Porta
     */
    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    /**
     * Código Postal
     */
    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    /**
     * Cidade
     */
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    /**
     * País
     */
    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
