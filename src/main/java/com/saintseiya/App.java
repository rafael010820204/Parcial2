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
 */
public class App {
    private static final CaballeroDAO caballeroDAO = new CaballeroDAO();
    private static final ArmaduraDAO armaduraDAO = new ArmaduraDAO();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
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
                case "7" -> filtrarCaballerosComplejos(scanner);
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
        System.out.println("4. Filtrar caballeros (filtro por criterio)");
        System.out.println("5. Consultar armaduras");
        System.out.println("6. Añadir armadura");
        System.out.println("7. Filtrar caballeros complejos (subopciones)");
        System.out.println("0. Salir");
    }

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

    // Filtro básico (se mantiene como está en tu proyecto)
    private static void filtrarCaballeros(Scanner scanner) {
        System.out.println("\n=== Filtrar Caballeros (filtro por criterio) ===");
        System.out.println("Puedes buscar por: nombre, constelación o rango (coincidencia parcial con LIKE desde DAO).");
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

    // Requisito 6/20: más subopciones en 7 (sin tocar la opción 4)
    private static void filtrarCaballerosComplejos(Scanner scanner) {
        System.out.println("\n=== Filtrar Caballeros (Complejos) ===");
        System.out.println("Elige subopción:");
        System.out.println("  1) nivel_poder > X");
        System.out.println("  2) nivel_poder BETWEEN A AND B");
        System.out.println("  3) rango = Oro");
        System.out.println("  4) rango = Bronce");
        System.out.println("  5) rango != Oro");
        System.out.println("Opción: ");

        String opcion = scanner.nextLine().trim();
        List<Caballero> resultados;

        switch (opcion) {
            case "1" -> {
                System.out.print("Ingrese X: ");
                int x = readInt(scanner);
                resultados = caballeroDAO.obtenerCaballerosConNivelPoderMayor(x);
            }
            case "2" -> {
                System.out.print("Ingrese A: ");
                int a = readInt(scanner);
                System.out.print("Ingrese B: ");
                int b = readInt(scanner);
                resultados = caballeroDAO.obtenerCaballerosConNivelPoderEntre(a, b);
            }
            case "3" -> resultados = caballeroDAO.obtenerCaballerosPorRango("Oro");
            case "4" -> resultados = caballeroDAO.obtenerCaballerosPorRango("Bronce");
            case "5" -> {
                resultados = caballeroDAO.obtenerCaballerosQueNoSonOro();
            }
            default -> {
                System.out.println("Opción inválida.");
                return;
            }
        }

        if (resultados.isEmpty()) {
            System.out.println("No se encontraron caballeros con ese criterio.");
            return;
        }

        System.out.println("Resultados encontrados: " + resultados.size());
        resultados.forEach(System.out::println);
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

