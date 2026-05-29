import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simulador de Baraja de Cartas ===\n");

        // Crear un mazo nuevo
        Deck mazo = new Deck();
        System.out.println("Mazo creado con " + mazo.cartasRestantes() + " cartas.\n");

        // Mostrar el mazo completo
        System.out.println(">>> MAZO COMPLETO (sin barajar) <<<");
        mazo.mostrarMazo();

        // Barajar el mazo
        System.out.println("\n>>> BARAJANDO EL MAZO <<<");
        mazo.barajar();
        System.out.println();

        // Robar cartas con manejo de excepciones
        System.out.println(">>> ROBANDO 3 CARTAS <<<");
        try {
            for (int i = 1; i <= 3; i++) {
                Card carta = mazo.robarCarta();
                System.out.println("Carta " + i + ": " + carta.getNombreCompleto());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Cartas restantes: " + mazo.cartasRestantes() + "\n");

        // Repartir una mano de 5 cartas
        System.out.println(">>> REPARTIENDO MANO DE 5 CARTAS <<<");
        try {
            ArrayList<Card> mano = mazo.repartirMano(5);
            System.out.println("Mano repartida:");
            for (Card carta : mano) {
                System.out.println("  " + carta.getNombreCompleto());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Cartas restantes: " + mazo.cartasRestantes() + "\n");

        // Demostrar manejo de excepciones con mazo vacío
        System.out.println(">>> PROBANDO EXCEPCIÓN: Repartir más cartas de las disponibles <<<");
        try {
            ArrayList<Card> manoGrande = mazo.repartirMano(100);
        } catch (Exception e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }

        // Demostrar excepción con cantidad negativa
        System.out.println("\n>>> PROBANDO EXCEPCIÓN: Cantidad negativa <<<");
        try {
            ArrayList<Card> manoInvalida = mazo.repartirMano(-3);
        } catch (Exception e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }

        // Vaciar el mazo completamente
        System.out.println("\n>>> VACIANDO EL MAZO <<<");
        try {
            while (mazo.cartasRestantes() > 0) {
                mazo.robarCarta();
            }
            System.out.println("Mazo vaciado. Cartas restantes: " + mazo.cartasRestantes());

            // Intentar robar de mazo vacío
            System.out.println("\nIntentando robar de mazo vacío...");
            Card carta = mazo.robarCarta();
        } catch (Exception e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }

        System.out.println("\n=== Fin del programa ===");
    }
}