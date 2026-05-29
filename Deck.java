import java.util.ArrayList;
import java.util.Collections;

public class Deck {
    // ATRIBUTOS
    // ArrayList es una COLECCIÓN que permite almacenar objetos de forma dinámica
    private ArrayList<Card> cartas;

    // CONSTRUCTOR
    // Crea un mazo completo de 52 cartas
    public Deck() {
        cartas = new ArrayList<>();
        String[] palos = {"Corazones", "Diamantes", "Tréboles", "Picas"};
        String[] valores = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};

        // Doble ciclo para crear todas las combinaciones
        for (String palo : palos) {
            for (String valor : valores) {
                cartas.add(new Card(palo, valor));
            }
        }
    }

    // MÉTODO1 barajar
    // Mezcla las cartas del mazo aleatoriamente
    public void barajar() {
        Collections.shuffle(cartas);
        System.out.println("El mazo ha sido barajado.");
    }

    // MÉTODO2 robarCarta
    // Saca una carta del tope del mazo
    // Usa MANEJO DE EXCEPCIONES (try-catch) del Tema 10
    public Card robarCarta() throws Exception {
        if (cartas.isEmpty()) {
            throw new Exception("No hay cartas en el mazo. El mazo está vacío.");
        }
        return cartas.remove(0);
    }

    // MÉTODO3 mostrarMazo
    // Muestra todas las cartas del mazo
    public void mostrarMazo() {
        if (cartas.isEmpty()) {
            System.out.println("El mazo está vacío.");
            return;
        }
        System.out.println("Cartas en el mazo (" + cartas.size() + "):");
        for (int i = 0; i < cartas.size(); i++) {
            System.out.print(cartas.get(i) + " ");
            // Salto de línea cada 13 cartas para que se vea ordenado
            if ((i + 1) % 13 == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }

    // MÉTODO4 cartasRestantes
    // Devuelve cuántas cartas quedan en el mazo
    public int cartasRestantes() {
        return cartas.size();
    }

    // MÉTODO5 repartirMano
    // Reparte una cantidad específica de cartas
    public ArrayList<Card> repartirMano(int cantidad) throws Exception {
        if (cantidad > cartas.size()) {
            throw new Exception("No hay suficientes cartas. Solicitadas: " + cantidad + ", Disponibles: " + cartas.size());
        }
        if (cantidad <= 0) {
            throw new Exception("La cantidad debe ser mayor a cero.");
        }
        ArrayList<Card> mano = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            mano.add(robarCarta());
        }
        return mano;
    }
}