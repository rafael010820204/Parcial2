package com.saintseiya;

import com.saintseiya.dao.ArmaduraDAO;
import com.saintseiya.dao.CaballeroDAO;
import com.saintseiya.model.Armadura;
import com.saintseiya.model.Caballero;

import java.util.List;
import java.util.Scanner;

/**
 * Aplicación principal: Saint Seiya Database.
 * Proporciona un menú interactivo para gestionar caballeros y armaduras.
 * 
 * Arquitectura:
 * - App.java: capa de presentación (menú, entrada usuario)
 * - CaballeroDAO / ArmaduraDAO: capa de acceso a datos
 * - Database.java: gestión centralizada de conexiones JDBC
 * - Modelos: representan datos (Caballero, Armadura)
 */
public class App {
    // DAOs estáticos para acceso a datos desde cualquier método
    private static final CaballeroDAO caballeroDAO = new CaballeroDAO();
    private static final ArmaduraDAO armaduraDAO = new ArmaduraDAO();

    /**
     * Punto de entrada de la aplicación.
     * Presenta un menú infinito (while true) que permite:
     * 1. Consultar caballeros
     * 2. Listar todos los caballeros
     * 3. Añadir caballero
     * 4. Filtrar caballeros
     * 5. Consultar armaduras
     * 6. Añadir armadura
     * 0. Salir
     * 
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Menú infinito: sigue ejecutándose hasta que el usuario selecciona "0. Salir"
        while (true) {
            printMenu();
            System.out.print("Seleccione una opción: ");
            String opcion = scanner.nextLine().trim();
            switch (opcion) {
                case "1" -> consultarCaballero(scanner);
                case "2" -> consultarTodosCaballeros();
                case "3" -> agregarCaballero(scanner);
                case "4" -> filtrarCaballeros(scanner);
                case "5" -> consultarTodasArmaduras();
                case "6" -> agregarArmadura(scanner);
                case "0" -> {
                    System.out.println("Saliendo...");
                    return;
                }
                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("=== Saint Seiya Database ===");
        System.out.println("1. Consultar caballero por ID");
        System.out.println("2. Consultar todos los caballeros");
        System.out.println("3. Añadir caballero");
        System.out.println("4. Filtrar caballeros");
        System.out.println("5. Consultar armaduras");
        System.out.println("6. Añadir armadura");
        System.out.println("0. Salir");
    }

    /**
     * Consulta un caballero específico por ID.
     * Solicita el ID al usuario y muestra todos sus datos incluida la armadura.
     * 
     * @param scanner Para leer entrada del usuario
     */
    private static void consultarCaballero(Scanner scanner) {
        System.out.print("Ingrese ID del caballero: ");
        int id = readInt(scanner);
        Caballero caballero = caballeroDAO.obtenerCaballeroPorId(id);

        if (caballero == null) {
            System.out.println("Caballero no encontrado.");
            return;
        }
        System.out.println(caballero);
        Armadura armadura = armaduraDAO.obtenerArmaduraPorId(caballero.getArmaduraId());

        if (armadura != null) {
            System.out.println("Armadura: " + armadura.getNombre() + " (" + armadura.getTipo() + ")");
        }
    }

    private static void consultarTodosCaballeros() {
        List<Caballero> caballeros = caballeroDAO.findAll();
        if (caballeros.isEmpty()) {
            System.out.println("No hay caballeros registrados.");
            return;
        }
        caballeros.forEach(System.out::println);
    }

    /**
     * Añade un nuevo caballero a la base de datos.
     * Solicita todos los datos necesarios y valida referencias a armaduras.
     * Los datos se insertan usando el DAO con PreparedStatement.
     * 
     * @param scanner Para leer entrada del usuario
     */
    private static void agregarCaballero(Scanner scanner) {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();
        System.out.print("Constelación: ");
        String constelacion = scanner.nextLine().trim();
        System.out.print("Rango: ");
        String rango = scanner.nextLine().trim();
        System.out.print("Cosmos: ");
        String cosmos = scanner.nextLine().trim();
        System.out.print("Nivel de poder: ");
        int poder = readInt(scanner);
        System.out.println("Armaduras disponibles:");
        List<Armadura> armaduras = armaduraDAO.findAll();
        armaduras.forEach(System.out::println);
        System.out.print("Armadura ID: ");
        int armaduraId = readInt(scanner);
        caballeroDAO.insert(new Caballero(nombre, constelacion, rango, cosmos, poder, armaduraId));
        System.out.println("Caballero agregado correctamente.");
    }

    /**
     * Filtra caballeros por criterio personalizado.
     * Permite búsquedas por nombre, constelación o rango.
     * Los resultados se obtienen usando findByFilter con LIKE (búsqueda parcial).
     * 
     * @param scanner Para leer entrada del usuario
     */
    private static void filtrarCaballeros(Scanner scanner) {
        System.out.println("\n=== Filtrar Caballeros ===");
        System.out.println("Puedes buscar por:");
        System.out.println("  - Nombre (ej: Seiya)");
        System.out.println("  - Constelación (ej: Dragón)");
        System.out.println("  - Rango (ej: Oro)");
        System.out.println("(La búsqueda es parcial, sensible a mayúsculas/minúsculas)");
        System.out.print("Ingrese criterio: ");
        String criterio = scanner.nextLine().trim();
        if (criterio.isEmpty()) {
            System.out.println("Criterio vacío. Operación cancelada.");
            return;
        }
        List<Caballero> caballeros = caballeroDAO.findByFilter(criterio);
        if (caballeros.isEmpty()) {
            System.out.println("No se encontraron caballeros con ese criterio.");
            return;
        }
        System.out.println("Resultados encontrados: " + caballeros.size());
        caballeros.forEach(System.out::println);
    }

    private static void consultarTodasArmaduras() {
        List<Armadura> armaduras = armaduraDAO.findAll();
        if (armaduras.isEmpty()) {
            System.out.println("No hay armaduras registradas.");
            return;
        }
        armaduras.forEach(System.out::println);
    }

    private static void agregarArmadura(Scanner scanner) {
        System.out.print("Nombre armadura: ");
        String nombre = scanner.nextLine().trim();
        System.out.print("Tipo: ");
        String tipo = scanner.nextLine().trim();
        System.out.print("Material: ");
        String material = scanner.nextLine().trim();
        System.out.print("Nivel de defensa: ");
        int defensa = readInt(scanner);
        armaduraDAO.insert(new Armadura(nombre, tipo, material, defensa));
        System.out.println("Armadura agregada correctamente.");
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Número inválido. Ingrese un valor numérico: ");
            }
        }
    }
}
