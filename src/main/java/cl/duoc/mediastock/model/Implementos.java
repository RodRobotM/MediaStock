package cl.duoc.mediastock.model;

public abstract class Implementos implements Arrendable{
// Datos comunes
    private final String codigo;
    private String marca;
    private String nombre;
    private String modelo;
    private String estado;
// Constructores
    public Implementos(String codigo, String marca, String nombre, String modelo, String estado) {
        codigo = codigo.toUpperCase();
        if (codigo.matches("[A-Z]-[0-9]{4}")) {
            this.codigo = codigo;
        } else {
            throw new IllegalArgumentException("Codigo no valido, debe tener una letra, un guion y cuatro numeros");
        }
        this.marca = marca;
        this.nombre = nombre;
        this.modelo = modelo;
        setEstado(estado);
    }
// get and set
    public String getCodigo() {
        return codigo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Implementos(String codigo) {
        this.codigo = codigo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getEstado() {
        return estado;
    }

    void setEstado(String estado) {
        estado = estado.toUpperCase();

        if (estado.equals("EN BODEGA") ||
                estado.equals("ARRENDADO") ||
                estado.equals("DEVUELTO") ||
                estado.equals("EN REVISIÓN")) {

            this.estado = estado;
        } else {
            throw new IllegalArgumentException("Estado no valido");
        }

    }
//  Metodo costo de arriendo
    public abstract int calculoCosto(int dias, int horasAtraso);

    @Override
    public void arrendar(){
        estado = estado.toUpperCase();
        if (estado.equals("EN BODEGA")){
            setEstado("ARRENDADO");
        }else {
            throw new IllegalArgumentException("El implemento no esta disponible");
        }
    }
    @Override
    public void devolver(){
        estado = estado.toUpperCase();
        if (estado.equals("ARRENDADO")){
            setEstado("DEVUELTO");
        }else{
            throw new IllegalArgumentException("El implemento no esta arrendado");
        }
    }

    public void revisar() {
        if (estado.equals("DEVUELTO")) {
            setEstado("EN REVISIÓN");
        } else {
            throw new IllegalArgumentException("El implemento debe estar devuelto");
        }
    }
}

