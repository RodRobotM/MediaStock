package cl.duoc.mediastock.model;

import java.util.Locale;

public class EquipoVideo extends Implementos{
// Datos
    private String resolucion;
    private int zoom;
    private int bateria;
// constructores
    public EquipoVideo(String codigo, String marca, String nombre, String modelo, String estado, String resolucion, int zoom, int bateria) {
        super(codigo, marca, nombre, modelo, estado);
        setResolucion(resolucion);
        setBateria(bateria);
        setZoom(zoom);
    }
//get and set

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        resolucion = resolucion.toUpperCase();
        if ("HD".equals(resolucion) || "FULL HD".equals(resolucion) || "4K".equals(resolucion)){
            this.resolucion = resolucion;
        }else {
            throw new IllegalArgumentException("Resolucion no valida");
        }

    }

    public int getZoom() {
        return zoom;
    }

    public void setZoom(int zoom) {
        if (zoom >= 1 && zoom <= 50){
            this.zoom = zoom;
        }else {
            throw new IllegalArgumentException("El zoom debe estar entre 1x y 50x");
        }
    }

    public int getBateria() {
        return bateria;
    }

    public void setBateria(int bateria) {
        if (bateria >= 1 && bateria <= 50){
            this.bateria = bateria;
        }else {
            throw new IllegalArgumentException("La bateria debe estar ente 1 y 24 hrs");
        }

    }

    // implementacion de metodos
    @Override
    public int calculoCosto(int dias, int horasAtraso) {
        return (dias * 30000) + (horasAtraso * 1000);
    }
}
