
package SuperleagueCJG.Models;



public class MatchEventType {

    /**
     * Nome do Tipo de Evento
     */
    private String name;

    public MatchEventType(String name) {
        this.name = name;
    }

    /**
     * Método que permite obter o Nome do Tipo de Evento
     * @return Retorna o Nome do Tipo de Evento
     */
    public String getName() {
        return name;
    }

    /**
     * Método que permite definir o Nome do Tipo de Evento
     * @param name Nome do Tipo
     */
    public void setName(String name) {
        this.name = name;
    }
}

