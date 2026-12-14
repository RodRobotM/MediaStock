package cl.duoc.mediastock.model;

import java.time.LocalDate;

/**
 * Modelo que representa un contrato de arriendo en MediaStock.
 * Almacena los datos del cliente, el equipo arrendado, el rango de fechas,
 * los días calculados, el total a pagar y el estado del contrato (ACTIVO / FINALIZADO).
 */
public class Arriendo {

    private int idArriendo;
    private String rutArrendador;
    private String nombreArrendador;
    private String direccion;
    private int telefono;
    private String codigoImplemento;
    private String categoria;
    private LocalDate fechaInicio;
    private LocalDate fechaTermino;
    private int dias;
    private double totalPagar;
    private String estadoArriendo;

    /**
     * Constructor completo utilizado al reconstruir registros desde la base de datos Oracle.
     */
    public Arriendo(int idArriendo, String rutArrendador, String nombreArrendador, String direccion,
                    int telefono, String codigoImplemento, String categoria, LocalDate fechaInicio,
                    LocalDate fechaTermino, int dias, double totalPagar, String estadoArriendo) {
        this.idArriendo = idArriendo;
        this.rutArrendador = rutArrendador;
        this.nombreArrendador = nombreArrendador;
        this.direccion = direccion;
        this.telefono = telefono;
        this.codigoImplemento = codigoImplemento;
        this.categoria = categoria;
        this.fechaInicio = fechaInicio;
        this.fechaTermino = fechaTermino;
        this.dias = dias;
        this.totalPagar = totalPagar;
        this.estadoArriendo = estadoArriendo;
    }

    /**
     * Retorna la tarifa diaria fija en pesos chilenos según la categoría del equipo.
     * - AUDIO: $15.000/día
     * - VIDEO: $25.000/día
     * - CABLEADO: $5.000/día
     *
     * @param categoria Nombre de la categoría del implemento.
     * @return Valor diario del arriendo.
     */
    public static double obtenerTarifaDiaria(String categoria) {
        return switch (categoria.toUpperCase()) {
            case "AUDIO" -> 15000.0;
            case "VIDEO" -> 25000.0;
            case "CABLEADO" -> 5000.0;
            default -> 10000.0;
        };
    }

    // Getters utilizados por TableView (PropertyValueFactory) y la capa de persistencia
    public int getIdArriendo() { return idArriendo; }
    public String getRutArrendador() { return rutArrendador; }
    public String getNombreArrendador() { return nombreArrendador; }
    public String getDireccion() { return direccion; }
    public int getTelefono() { return telefono; }
    public String getCodigoImplemento() { return codigoImplemento; }
    public String getCategoria() { return categoria; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaTermino() { return fechaTermino; }
    public int getDias() { return dias; }
    public double getTotalPagar() { return totalPagar; }
    public String getEstadoArriendo() { return estadoArriendo; }
}