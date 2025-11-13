package com.biblioteca.cli;

import java.util.Scanner;

/**
 * Presenta el menú y recoge entradas del usuario.
 */
public class MenuConsola {
    private final Scanner scanner = new Scanner(System.in);

    public int mostrarYLeerOpcion() {
        System.out.println("\n==== MENÚ BIBLIOTECA ====");
        System.out.println("1. Registrar libro");
        System.out.println("2. Registrar miembro");
        System.out.println("3. Listar catálogo");
        System.out.println("4. Buscar libro (título/autor)");
        System.out.println("5. Prestar libro");
        System.out.println("6. Devolver libro");
        System.out.println("7. Ver préstamos activos de un miembro");
        System.out.println("8. Salir");
        System.out.print("Elige opción: ");
        String raw = scanner.nextLine();
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String leerLinea(String etiqueta) {
        System.out.print(etiqueta + ": ");
        return scanner.nextLine().trim();
    }

    public void pausar() {
        System.out.println("Presiona ENTER para continuar...");
        scanner.nextLine();
    }
}