package cl.duoc.mediastock.model;
import java.util.ArrayList;
public class Arrendador {
//Datos
    private String nombre;
    private String rut;
    private String direccion;
    private int numero;
    private ArrayList<Implementos> implementosArrendados;
//Constructor

    public Arrendador(String nombre, String rut, String direcion, int numero) {
        this.nombre = nombre;
        this.rut = rut;
        this.direccion = direcion;
        this.numero = numero;
        this.implementosArrendados = new ArrayList<>();
    }

//Getter and setter

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty() ){
            this.nombre = nombre;
        }else {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }

    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut != null && (rut.length() == 10)){
            this.rut = rut.toUpperCase();
        }else{
            throw new IllegalArgumentException("Rut invalido ej: 12345678-9 ");
        }
    }

    public String getDirecion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        if (direccion != null && !direccion.trim().isEmpty()){
            this.direccion = direccion;
        }else {
            throw new IllegalArgumentException("La direccion no puede estar vacia");
        }

    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (numero>= 100000000 && numero <= 999999999){
            this.numero = numero;
        }else {
            throw new IllegalArgumentException("El numero debe ser de 9 digitos");
        }

    }

    public ArrayList<Implementos> getImplementosArrendados() {
        return implementosArrendados;
    }

//Metodos
    public void arrendarImplemento(Implementos implemento) {
        if (implementosArrendados.size() < 5) {
            implemento.arrendar();
            implementosArrendados.add(implemento);
        } else {
            throw new IllegalArgumentException("Maximo de 5 implementos arrendados");
        }
    }

    public void devolverImplemento(Implementos implemento) {
        if (implementosArrendados.contains(implemento)) {
            implemento.devolver();
            implementosArrendados.remove(implemento);
        } else {
            throw new IllegalArgumentException("El implemento no pertenece a este arriendo");
        }
    }
}
