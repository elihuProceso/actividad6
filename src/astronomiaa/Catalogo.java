package astronomiaa;

import java.util.ArrayList;
import java.util.Collections;
import astronomia.excepciones.ExcepcionDatoNulo;

public class Catalogo {
    // Atributo
    private ArrayList<CuerpoCeleste> cuerpos;

    public Catalogo() {
        this.cuerpos = new ArrayList<>();
    }

    public void agregarCuerpo(CuerpoCeleste cuerpo) throws ExcepcionDatoNulo {
        if (cuerpo == null) {
            throw new ExcepcionDatoNulo("No se puede agregar un cuerpo celeste nulo");
        }
        cuerpos.add(cuerpo);
        System.out.println("Cuerpo agregado: " + cuerpo.getNombre());
    }

    public void eliminarCuerpo(String nombre) throws ExcepcionDatoNulo {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ExcepcionDatoNulo("El nombre no puede ser nulo o vacío");
        }
        for (int i = 0; i < cuerpos.size(); i++) {
            if (cuerpos.get(i).getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Eliminando: " + cuerpos.get(i).getNombre());
                cuerpos.remove(i);
                return;
            }
        }
        System.out.println("Cuerpo celeste no encontrado: " + nombre);
    }

    public CuerpoCeleste buscarCuerpo(String nombre) throws ExcepcionDatoNulo {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ExcepcionDatoNulo("El nombre no puede ser nulo o vacío");
        }
        for (CuerpoCeleste c : cuerpos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        System.out.println("Cuerpo no encontrado: " + nombre);
        return null;
    }

    public void listarCuerpos() {
        if (cuerpos.isEmpty()) {
            System.out.println("El catálogo está vacío.");
        } else {
            System.out.println("\n--- Catálogo de Cuerpos Celestes ---");
            for (CuerpoCeleste c : cuerpos) {
                System.out.println(c);
            }
            System.out.println("Total: " + cuerpos.size() + " cuerpos.\n");
        }
    }

    public void ordenarPorNombre() {
        Collections.sort(cuerpos);
        System.out.println("Catálogo ordenado por nombre.");
    }

    public void ordenarPorDistancia() {
        Collections.sort(cuerpos, CuerpoCeleste.comparadorPorDistancia);
        System.out.println("Catálogo ordenado por distancia.");
    }

    public ArrayList<CuerpoCeleste> getCuerpos() {
        return cuerpos;
    }

    @Override
    public String toString() {
        return "Catalogo{cuerpos=" + cuerpos + '}';
    }
}