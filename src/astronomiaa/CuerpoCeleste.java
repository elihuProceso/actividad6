package astronomiaa;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import astronomia.excepciones.*;

public class CuerpoCeleste implements Comparable<CuerpoCeleste> {
    // Atributos
    private String nombre;
    private double latitud;
    private char direccionLatitud; // 'N' o 'S'
    private double longitud;
    private char direccionLongitud; // 'E' o 'O'
    private String periodo;
    private double distancia;
    private String unidadDistancia; // "años luz" o "km/s"
    private String[] composicion;   // Opcional

    // Lista de meses válidos
    private static final String[] MESES_VALIDOS = {
            "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
            "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    };

    public static Comparator<CuerpoCeleste> comparadorPorDistancia =
            new Comparator<CuerpoCeleste>() {
                @Override
                public int compare(CuerpoCeleste c1, CuerpoCeleste c2) {
                    return Double.compare(c1.distancia, c2.distancia);
                }
            };

    public static Comparator<CuerpoCeleste> comparadorPorLatitud =
            new Comparator<CuerpoCeleste>() {
                @Override
                public int compare(CuerpoCeleste c1, CuerpoCeleste c2) {
                    double lat1 = (c1.direccionLatitud == 'N') ? c1.latitud : -c1.latitud;
                    double lat2 = (c2.direccionLatitud == 'N') ? c2.latitud : -c2.latitud;
                    return Double.compare(lat1, lat2);
                }
            };

    // Constructor con excepciones
    public CuerpoCeleste(String nombre, double latitud, char direccionLatitud,
                         double longitud, char direccionLongitud, String periodo,
                         double distancia, String unidadDistancia)
            throws ExcepcionDatoNulo, ExcepcionRangoInvalido,
            ExcepcionTipoDeDatoInvalido, ExcepcionMesInvalido {

        setNombre(nombre);
        setLatitud(latitud);
        setDireccionLatitud(direccionLatitud);
        setLongitud(longitud);
        setDireccionLongitud(direccionLongitud);
        setPeriodo(periodo);
        setDistancia(distancia);
        setUnidadDistancia(unidadDistancia);

        this.composicion = null;
    }

    // Método auxiliar para validar mes
    private boolean esMesValido(String mes) {
        if (mes == null) return false;
        for (String m : MESES_VALIDOS) {
            if (m.equalsIgnoreCase(mes)) {
                return true;
            }
        }
        return false;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getLatitud() {
        return latitud;
    }

    public char getDireccionLatitud() {
        return direccionLatitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public char getDireccionLongitud() {
        return direccionLongitud;
    }

    public String getPeriodo() {
        return periodo;
    }

    public double getDistancia() {
        return distancia;
    }

    public String getUnidadDistancia() {
        return unidadDistancia;
    }

    public String[] getComposicion() {
        return composicion;
    }

    // Setters con validaciones y excepciones
    public void setNombre(String nombre) throws ExcepcionDatoNulo {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ExcepcionDatoNulo("El nombre no puede ser nulo o vacío");
        }
        this.nombre = nombre;
    }

    public void setLatitud(double latitud) throws ExcepcionRangoInvalido {
        if (latitud < 0 || latitud > 180) {
            throw new ExcepcionRangoInvalido("La latitud debe estar entre 0 y 180 grados. Valor ingresado: " + latitud);
        }
        this.latitud = latitud;
    }

    public void setDireccionLatitud(char direccionLatitud) throws ExcepcionTipoDeDatoInvalido {
        if (direccionLatitud != 'N' && direccionLatitud != 'S') {
            throw new ExcepcionTipoDeDatoInvalido("Dirección de latitud debe ser 'N' o 'S'. Valor ingresado: " + direccionLatitud);
        }
        this.direccionLatitud = direccionLatitud;
    }

    public void setLongitud(double longitud) throws ExcepcionRangoInvalido {
        if (longitud < 0 || longitud > 180) {
            throw new ExcepcionRangoInvalido("La longitud debe estar entre 0 y 180 grados. Valor ingresado: " + longitud);
        }
        this.longitud = longitud;
    }

    public void setDireccionLongitud(char direccionLongitud) throws ExcepcionTipoDeDatoInvalido {
        if (direccionLongitud != 'E' && direccionLongitud != 'O') {
            throw new ExcepcionTipoDeDatoInvalido("Dirección de longitud debe ser 'E' u 'O'. Valor ingresado: " + direccionLongitud);
        }
        this.direccionLongitud = direccionLongitud;
    }

    public void setPeriodo(String periodo) throws ExcepcionMesInvalido, ExcepcionDatoNulo {
        if (periodo == null) {
            throw new ExcepcionDatoNulo("El periodo no puede ser nulo");
        }
        if (!esMesValido(periodo)) {
            throw new ExcepcionMesInvalido("Mes no válido: " + periodo + ". Debe ser un mes del año (Enero a Diciembre)");
        }
        this.periodo = periodo;
    }

    public void setDistancia(double distancia) throws ExcepcionRangoInvalido {
        if (distancia <= 0) {
            throw new ExcepcionRangoInvalido("La distancia debe ser mayor a 0. Valor ingresado: " + distancia);
        }
        this.distancia = distancia;
    }

    public void setUnidadDistancia(String unidadDistancia) throws ExcepcionDatoNulo {
        if (unidadDistancia == null || unidadDistancia.trim().isEmpty()) {
            throw new ExcepcionDatoNulo("La unidad de distancia no puede ser nula o vacía");
        }
        this.unidadDistancia = unidadDistancia;
    }

    public void setComposicion(String[] composicion) {
        this.composicion = composicion;
    }

    public double calcularDesplazamiento(CuerpoCeleste otraObservacion) throws ExcepcionDatoNulo {
        if (otraObservacion == null) {
            throw new ExcepcionDatoNulo("La otra observación no puede ser nula");
        }
        double lat1 = (direccionLatitud == 'N') ? latitud : -latitud;
        double lat2 = (otraObservacion.getDireccionLatitud() == 'N') ?
                otraObservacion.getLatitud() : -otraObservacion.getLatitud();

        double lon1 = (direccionLongitud == 'E') ? longitud : -longitud;
        double lon2 = (otraObservacion.getDireccionLongitud() == 'E') ?
                otraObservacion.getLongitud() : -otraObservacion.getLongitud();

        double diferenciaLat = lat2 - lat1;
        double diferenciaLon = lon2 - lon1;

        return Math.sqrt(Math.pow(diferenciaLat, 2) + Math.pow(diferenciaLon, 2));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CuerpoCeleste otro = (CuerpoCeleste) obj;
        return Double.compare(otro.latitud, latitud) == 0 &&
                Double.compare(otro.longitud, longitud) == 0 &&
                Objects.equals(nombre, otro.nombre) &&
                direccionLatitud == otro.direccionLatitud &&
                direccionLongitud == otro.direccionLongitud;
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, latitud, direccionLatitud, longitud, direccionLongitud);
    }

    @Override
    public int compareTo(CuerpoCeleste otro) {
        return this.nombre.compareTo(otro.nombre);
    }

    @Override
    public String toString() {
        return "CuerpoCeleste{" +
                "nombre='" + nombre + '\'' +
                ", latitud=" + latitud + direccionLatitud +
                ", longitud=" + longitud + direccionLongitud +
                ", periodo='" + periodo + '\'' +
                ", distancia=" + distancia + " " + unidadDistancia +
                ", composicion=" + Arrays.toString(composicion) +
                '}';
    }
}