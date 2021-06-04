package SuperleagueCJG;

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
     * Morada do Estádio
     */
    private String address;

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
     * @param address Morada do Estádio
     */
    public Stadium (int id, String name, String address) {
        this.setId(id);
        this.setName(name);
        this.setAddress(address);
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
     * Método que permite obter a Morada do Estádio
     * @return Retorna a Morada do Estádio
     */
    public String getAddress() {
        return address;
    }

    /**
     * Método que permite definir a Morada do Estádio
     * @param address Morada do Estádio
     */
    public void setAddress(String address) {
        this.address = address;
    }
}

