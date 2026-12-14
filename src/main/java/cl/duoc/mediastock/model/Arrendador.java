package cl.duoc.mediastock.model;

import java.util.ArrayList;

/**
 * Modelo de dominio que representa a un cliente (Arrendador) dentro del sistema MediaStock.
 * Aplica validaciones de integridad de datos en sus setters y controla el límite máximo
 * de implementos arrendados simultáneamente.
 */
public class Arrendador {

    // Atributos privados del arrendador
    private String nombre;
    private String rut;
    private String direccion;
    private int numero;
    private ArrayList<Implementos> implementosArrendados;

    /**
     * Constructor que inicializa un Arrendador validando todos sus campos mediante los setters.
     *
     * @param nombre    Nombre completo del cliente.
     * @param rut       RUT chileno con guion (10 caracteres, ej: 12345678-9).
     * @param direccion Domicilio del cliente.
     * @param numero    Teléfono móvil o fijo de 9 dígitos.
     */
    public Arrendador(String nombre, String rut, String direccion, int numero) {
        setNombre(nombre);
        setRut(rut);
        setDireccion(direccion);
        setNumero(numero);
        this.implementosArrendados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * Valida que el nombre no sea nulo ni esté compuesto solo por espacios en blanco.
     */
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
    }

    public String getRut() {
        return rut;
    }

    /**
     * Valida que el RUT tenga exactamente 10 caracteres (formato XXXXXXXX-X) y lo normaliza a mayúsculas.
     */
    public void setRut(String rut) {
        if (rut != null && (rut.length() == 10)) {
            this.rut = rut.toUpperCase();
        } else {
            throw new IllegalArgumentException("Rut invalido ej: 12345678-9 ");
        }
    }

    public String getDirecion() {
        return direccion;
    }

    /**
     * Valida que la dirección física no esté vacía.
     */
    public void setDireccion(String direccion) {
        if (direccion != null && !direccion.trim().isEmpty()) {
            this.direccion = direccion;
        } else {
            throw new IllegalArgumentException("La direccion no puede estar vacia");
        }
    }

    public int getNumero() {
        return numero;
    }

    /**
     * Valida que el número telefónico esté dentro del rango numérico de 9 dígitos (100000000 - 999999999).
     */
    public void setNumero(int numero) {
        if (numero >= 100000000 && numero <= 999999999) {
            this.numero = numero;
        } else {
            throw new IllegalArgumentException("El numero debe ser de 9 digitos");
        }
    }

    public ArrayList<Implementos> getImplementosArrendados() {
        return implementosArrendados;
    }

    /**
     * Asocia un implemento al arrendador en memoria, verificando la regla de negocio de máximo 5 equipos
     * y delegando el cambio de estado interno al implemento.
     */
    public void arrendarImplemento(Implementos implemento) {
        if (implementosArrendados.size() < 5) {
            implemento.arrendar();
            implementosArrendados.add(implemento);
        } else {
            throw new IllegalArgumentException("Maximo de 5 implementos arrendados");
        }
    }

    /**
     * Registra la devolución de un implemento asociado al cliente, cambiando su estado a DEVUELTO.
     */
    public void devolverImplemento(Implementos implemento) {
        if (implementosArrendados.contains(implemento)) {
            implemento.devolver();
            implementosArrendados.remove(implemento);
        } else {
            throw new IllegalArgumentException("El implemento no pertenece a este arriendo");
        }
    }
}