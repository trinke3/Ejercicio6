package org.example;

import java.util.ArrayList;

public class Main {

    // 🔍 MÉTODO DE BÚSQUEDA: libro más antiguo
    public static LibroElectronico buscarLibroMasAntiguo(ArrayList<LibroElectronico> lista) {

        if (lista.isEmpty()) {
            return null;
        }

        LibroElectronico masAntiguo = lista.get(0);

        for (LibroElectronico libro : lista) {
            if (libro.getAnioPublicacion() < masAntiguo.getAnioPublicacion()) {
                masAntiguo = libro;
            }
        }

        return masAntiguo;
    }

    public static void main(String[] args) {

        // 📚 Colección de recursos
        ArrayList<RecursoDigital> recursos = new ArrayList<>();

        // Agregar libros electrónicos
        recursos.add(new LibroElectronico("Java Básico", "Sebastian Pulgarin", 2026, "PDF", 2.5, 200, true));
        recursos.add(new LibroElectronico("Estructuras de Datos", "Ana sofia", 2015, "EPUB", 3.0, 350, false));
        recursos.add(new LibroElectronico("POO Avanzado", "Pedro perez", 2017, "PDF", 4.1, 500, true));

        // Agregar recursos digitales genéricos
        recursos.add(new RecursoDigital("Manual HTML", "Carlos pardo", 2017, "PDF", 1.5));
        recursos.add(new RecursoDigital("Guía CSS", "Elsa Baron", 2011, "EPUB", 2.2));

        // ✅ Polimorfismo
        System.out.println("📖 LISTA DE RECURSOS:\n");
        for (RecursoDigital r : recursos) {
            System.out.println(r.obtenerResumen());
        }

        // 🔎 Filtrar solo libros electrónicos
        ArrayList<LibroElectronico> libros = new ArrayList<>();

        for (RecursoDigital r : recursos) {
            if (r instanceof LibroElectronico) {
                libros.add((LibroElectronico) r);
            }
        }

        // 🔍 Buscar el más antiguo
        LibroElectronico masAntiguo = buscarLibroMasAntiguo(libros);

        System.out.println("\n📚 LIBRO MÁS ANTIGUO:");
        if (masAntiguo != null) {
            System.out.println(masAntiguo.obtenerResumen());
        }
    }
}