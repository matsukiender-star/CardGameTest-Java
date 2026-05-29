public class Card {
    // ATRIBUTOS
    private String palo;    // Corazones, Diamantes, Tréboles, Picas
    private String valor;   // A, 2, 3, 4, 5, 6, 7, 8, 9, 10, J, Q, K

    // CONSTRUCTOR
    public Card(String palo, String valor) {
        this.palo = palo;
        this.valor = valor;
    }

    // MÉTODO1 Getters
    public String getPalo() {
        return palo;
    }

    public String getValor() {
        return valor;
    }

    // MÉTODO2 getNombreCompleto
    // Devuelve el nombre completo de la carta, ej: "As de Corazones"
    public String getNombreCompleto() {
        String nombreValor;
        switch (valor) {
            case "A":  nombreValor = "As"; break;
            case "J":  nombreValor = "Jota"; break;
            case "Q":  nombreValor = "Reina"; break;
            case "K":  nombreValor = "Rey"; break;
            default:   nombreValor = valor; break;
        }
        return nombreValor + " de " + palo;
    }

    // MÉTODO3 mostrarCarta
    // Imprime la carta en consola con formato bonito
    public void mostrarCarta() {
        System.out.println("[" + valor + " " + palo + "]");
    }

    // MÉTODO4 toString
    // Para cuando se imprime el objeto directamente
    @Override
    public String toString() {
        return "[" + valor + " " + palo + "]";
    }
}