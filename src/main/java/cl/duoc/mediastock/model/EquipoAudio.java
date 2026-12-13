package cl.duoc.mediastock.model;

public class EquipoAudio extends Implementos {
// Datos
    private String tipoConexion;
    private int cantCanales;

// constructores

    public EquipoAudio(String codigo, String marca, String nombre, String modelo, String estado, String tipoConexion, int cantCanales) {
        super(codigo, marca, nombre, modelo, estado);
        this.tipoConexion = tipoConexion;
        this.cantCanales = cantCanales;
    }

//get and set

    public String getTipoConexion() {
        return tipoConexion;
    }

    public void setTipoConexion(String tipoConexion) {
        tipoConexion = tipoConexion.toUpperCase();
        if (tipoConexion.equals("CABLEADO") || tipoConexion.equals("INALAMBRICO")){
            this.tipoConexion = tipoConexion;
        }else {
            throw new IllegalArgumentException("El tipo de conexion debe ser cableado o inalambrico");
        }

    }

    public int getCantCanales() {
        return cantCanales;
    }

    public void setCantCanales(int cantCanales) {
        if (cantCanales >= 1 && cantCanales <= 32){
            this.cantCanales = cantCanales;
        }else {
            throw new IllegalArgumentException("La cantidad de canales debe estar entre 1 y 32");
        }
    }

    // implementacion de metodos
    @Override
    public int calculoCosto(int dias, int horasAtraso) {
        return (dias * 25000) + (horasAtraso * 1000);
    }
}
