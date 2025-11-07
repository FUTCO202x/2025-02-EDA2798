import java.math.BigDecimal;
import java.util.Scanner;

import model.Cards;
import services.CardService;

public class App {

    private static final CardService cardService = new CardService();

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMainMenu();
                String option = sc.nextLine().trim();
                switch (option) {
                    case "1":
                        runCrudMenu(sc, "Cards");
                        break;
                    case "0":
                        running = false;
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n=== Menú Principal ===");
        System.out.println("1. Cards");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void runCrudMenu(Scanner sc, String entityName) {
        boolean back = false;
        while (!back) {
            printCrudMenu(entityName);
            String opt = sc.nextLine().trim();
            switch (opt) {
                case "1":
                    createCard(sc);
                    break;
                case "2":
                    readCard(sc);
                    break;
                case "3":
                    listCards();
                    break;
                case "4":
                    updateCard(sc);
                    break;
                case "5":
                    deleteCard(sc);
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static void printCrudMenu(String entityName) {
        System.out.println("\n--- " + entityName + " CRUD ---");
        System.out.println("1. Create");
        System.out.println("2. Read by id");
        System.out.println("3. List all");
        System.out.println("4. Update");
        System.out.println("5. Delete");
        System.out.println("0. Back");
        System.out.print("Seleccione una opción: ");
    }

    private static void createCard(Scanner sc) {
        System.out.println("\n== Crear nueva tarjeta ==");
        System.out.print("Número de tarjeta: ");
        String number = sc.nextLine().trim();
        System.out.print("Tipo (Debit o Credit): ");
        String type = sc.nextLine().trim();
        System.out.print("Límite total: ");
        BigDecimal totalLimit = new BigDecimal(sc.nextLine().trim());
        System.out.print("Monto usado: ");
        BigDecimal amountUsed = new BigDecimal(sc.nextLine().trim());
        BigDecimal available = totalLimit.subtract(amountUsed);

        Cards card = new Cards(number, type, totalLimit, amountUsed, available);
        cardService.save(card);
        System.out.println("Tarjeta creada exitosamente.");
    }

    private static void readCard(Scanner sc) {
        System.out.print("Ingrese el número de tarjeta a buscar: ");
        String id = sc.nextLine().trim();
        cardService.findById(id).ifPresentOrElse(
                c -> System.out.println("Encontrada: " + c),
                () -> System.out.println("Tarjeta no encontrada."));
    }

    private static void listCards() {
        System.out.println("\n== Listado de tarjetas ==");
        cardService.findAll().forEach(System.out::println);
    }

    private static void updateCard(Scanner sc) {
        System.out.print("Ingrese el número de tarjeta a actualizar: ");
        String id = sc.nextLine().trim();

        cardService.findById(id).ifPresentOrElse(existing -> {
            System.out.println("Tarjeta actual: " + existing);

            System.out.print("Nuevo tipo (deje vacío para no cambiar): ");
            String type = sc.nextLine().trim();
            if (!type.isEmpty()) existing.setType(type);

            System.out.print("Nuevo límite total (deje vacío para no cambiar): ");
            String totalStr = sc.nextLine().trim();
            if (!totalStr.isEmpty()) existing.setTotalLimit(new BigDecimal(totalStr));

            System.out.print("Nuevo monto usado (deje vacío para no cambiar): ");
            String usedStr = sc.nextLine().trim();
            if (!usedStr.isEmpty()) existing.setAmountUsed(new BigDecimal(usedStr));

            // Recalcula disponible
            existing.setAvailable(existing.getTotalLimit().subtract(existing.getAmountUsed()));

            cardService.save(existing);
            System.out.println("Tarjeta actualizada correctamente.");
        }, () -> System.out.println("No existe una tarjeta con ese número."));
    }

    private static void deleteCard(Scanner sc) {
        System.out.print("Ingrese el número de tarjeta a eliminar: ");
        String idDel = sc.nextLine().trim();
        boolean deleted = cardService.deleteById(idDel);
        if (deleted) {
            System.out.println("Tarjeta eliminada con éxito.");
        } else {
            System.out.println("No se encontró ninguna tarjeta con ese número.");
        }
    }
}
