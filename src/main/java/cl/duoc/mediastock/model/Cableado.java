package cl.duoc.mediastock.model;

public class Cableado extends Implementos {
// Datos
    private String tipoCable;
    private double largoCable;

// constructores

    public Cableado(String codigo, String marca, String nombre, String modelo, String estado, String tipoCable, double largoCable) {
        super(codigo, marca, nombre, modelo, estado);
        this.tipoCable = tipoCable;
        this.largoCable = largoCable;
    }

//get and set


    public String getTipoCable() {
        return tipoCable;
    }

    public void setTipoCable(String tipoCable) {
        tipoCable = tipoCable.toUpperCase();
        if (tipoCable.equals("CARGA") || tipoCable.equals("DATOS") ||tipoCable.equals("ALIMENTACION") ||tipoCable.equals("AUDIO") ||tipoCable.equals("VIDEO") ){
            this.tipoCable = tipoCable;
        }else {
            throw new IllegalArgumentException("El tipo de conexion debe ser cableado o inalambrico");
        }

    }

    public double getLargoCable() {
        return largoCable;
    }

    public void setLargoCable(double largoCable) {
        if (largoCable >= 0.5 && largoCable <= 100){
            this.largoCable = largoCable;
        }else {
            throw new IllegalArgumentException("La cantidad de canales debe estar entre 1 y 32");
        }

    }

    // implementacion de metodos
    @Override
    public int calculoCosto(int dias, int horasAtraso) {
        return (dias * 10000) + (horasAtraso * 1000);
    }

}

