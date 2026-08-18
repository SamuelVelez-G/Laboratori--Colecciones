import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SistemaBiblioteca {

    // HashMap: acceso directo por código, O(1)
    private Map<String, Material> catalogo = new HashMap<>();

    // Map de ArrayLists: una fila de espera distinta por cada material
    private Map<String, List<String>> listaEspera = new HashMap<>();

    // HashSet: solo importa unicidad + contains(), no el orden
    private Set<String> miembros = new HashSet<>();

    // ---------- Catálogo (HashMap) ----------

    public void registrarMaterial(Material m) {
        catalogo.put(m.getCodigo(), m);
    }

    public Material buscarMaterial(String codigo) {
        return catalogo.get(codigo); // null si no existe, no lanza excepción
    }

    public void mostrarCatalogo() {
        for (Map.Entry<String, Material> entry : catalogo.entrySet()) {
            entry.getValue().mostrarInfo();
        }
    }

    // ---------- Lista de espera (ArrayList) ----------

    public void agregarEspera(String codigoMaterial, String usuario) {
        if (!listaEspera.containsKey(codigoMaterial)) {
            listaEspera.put(codigoMaterial, new ArrayList<>());
        }
        listaEspera.get(codigoMaterial).add(usuario);
    }

    public String siguienteEnEspera(String codigoMaterial) {
        List<String> fila = listaEspera.get(codigoMaterial);
        if (fila == null || fila.isEmpty()) {
            return null;
        }
        return fila.remove(0); // por índice: el más antiguo en la fila
    }

    // ---------- Membresías (HashSet) ----------

    public boolean registrarMiembro(String usuario) {
        return miembros.add(usuario); // true si era nuevo, false si ya existía
    }

    public boolean tieneMembresia(String usuario) {
        return miembros.contains(usuario);
    }
}