public class Main {
    public static void main(String[] args) {
        SistemaBiblioteca sistema = new SistemaBiblioteca();

        // ===== HashMap - catálogo =====
        Libro libro1 = new Libro("BK-2024-001", "Cien Años de Soledad", 1967, true, "Gabriel García Márquez", "978-0307474728");
        Libro libro2 = new Libro("BK-2024-002", "El Quijote", 1605, true, "Miguel de Cervantes", "978-8420412146");
        Revista revista1 = new Revista("RV-2024-001", "Tech Monthly", 2024, true, 87, "Tecnología");
        Revista revista2 = new Revista("RV-2024-002", "Ciencia Hoy", 2024, true, 34, "Ciencias");

        sistema.registrarMaterial(libro1);
        sistema.registrarMaterial(libro2);
        sistema.registrarMaterial(revista1);
        sistema.registrarMaterial(revista2);

        System.out.println("=== Buscar material existente ===");
        Material encontrado = sistema.buscarMaterial("BK-2024-001");
        if (encontrado != null) {
            encontrado.mostrarInfo();
        }

        System.out.println("\n=== Buscar material inexistente ===");
        Material noExiste = sistema.buscarMaterial("BK-9999-999");
        System.out.println("Resultado: " + noExiste); // null, sin excepción

        System.out.println("\n=== Catálogo completo (polimorfismo, sin if) ===");
        sistema.mostrarCatalogo();

        // ===== ArrayList - lista de espera =====
        System.out.println("\n=== Lista de espera ===");
        libro1.setDisponible(false); // se marca como prestado

        sistema.agregarEspera("BK-2024-001", "Ana");
        sistema.agregarEspera("BK-2024-001", "Luis");
        sistema.agregarEspera("BK-2024-001", "Carla");

        System.out.println("Siguiente en espera: " + sistema.siguienteEnEspera("BK-2024-001")); // Ana
        System.out.println("Siguiente en espera: " + sistema.siguienteEnEspera("BK-2024-001")); // Luis

        // ===== HashSet - membresías =====
        System.out.println("\n=== Membresías ===");
        System.out.println("Registrar Ana: " + sistema.registrarMiembro("Ana"));
        System.out.println("Registrar Luis: " + sistema.registrarMiembro("Luis"));
        System.out.println("Registrar Carla: " + sistema.registrarMiembro("Carla"));
        System.out.println("Registrar Ana de nuevo: " + sistema.registrarMiembro("Ana")); // false, ya existía

        System.out.println("¿Ana tiene membresía? " + sistema.tieneMembresia("Ana"));
        System.out.println("¿Pedro tiene membresía? " + sistema.tieneMembresia("Pedro"));
    }
}