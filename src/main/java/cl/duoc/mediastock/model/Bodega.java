package cl.duoc.mediastock.model;
import java.util.ArrayList;
public class Bodega {

    private ArrayList<Implementos> implementos;

    private static final int MAX_VIDEO = 30;
    private static final int MAX_AUDIO = 20;
    private static final int MAX_CABLEADO = 100;
// constructor

    public Bodega() {
        this.implementos = new ArrayList<>();
    }

// get

    public ArrayList<Implementos> getImplementos() {
        return implementos;
    }

// Metodos

    public boolean existeCodigo(String codigo) {
        for (Implementos implemento : implementos) {
            if (implemento.getCodigo().equals(codigo.toUpperCase())) {
                return true;
            }
        }
        return false;
    }

    public void registrarImplemento(Implementos implemento) {

        if (existeCodigo(implemento.getCodigo())) {
            throw new IllegalArgumentException("El codigo ya existe");

        } else if (!implemento.getEstado().equals("EN REVISIÓN")) {

            if (implemento instanceof EquipoVideo &&
                    contarVideo() >= MAX_VIDEO) {
                throw new IllegalArgumentException("Limite de equipos de video alcanzado");

            } else if (implemento instanceof EquipoAudio &&
                    contarAudio() >= MAX_AUDIO) {
                throw new IllegalArgumentException("Limite de equipos de audio alcanzado");

            } else if (implemento instanceof Cableado &&
                    contarCableado() >= MAX_CABLEADO) {
                throw new IllegalArgumentException("Limite de cableado alcanzado");
            }
        }

        implementos.add(implemento);
    }

    public int contarVideo() {
        int cantidad = 0;

        for (Implementos implemento : implementos) {
            if (implemento instanceof EquipoVideo &&
                    !implemento.getEstado().equals("EN REVISIÓN")) {
                cantidad++;
            }
        }

        return cantidad;
    }

    public int contarAudio() {
        int cantidad = 0;

        for (Implementos implemento : implementos) {
            if (implemento instanceof EquipoAudio &&
                    !implemento.getEstado().equals("EN REVISIÓN")) {
                cantidad++;
            }
        }

        return cantidad;
    }

    public int contarCableado() {
        int cantidad = 0;

        for (Implementos implemento : implementos) {
            if (implemento instanceof Cableado &&
                    !implemento.getEstado().equals("EN REVISIÓN")) {
                cantidad++;
            }
        }

        return cantidad;
    }

    public void reincorporarImplemento(Implementos implemento) {

        if (!implementos.contains(implemento)) {
            throw new IllegalArgumentException("Implemento no registrado");

        } else if (!implemento.getEstado().equals("EN REVISIÓN")) {
            throw new IllegalArgumentException("El implemento debe estar en revision");

        } else if (implemento instanceof EquipoVideo &&
                contarVideo() >= MAX_VIDEO) {
            throw new IllegalArgumentException("Limite de video alcanzado");

        } else if (implemento instanceof EquipoAudio &&
                contarAudio() >= MAX_AUDIO) {
            throw new IllegalArgumentException("Limite de audio alcanzado");

        } else if (implemento instanceof Cableado &&
                contarCableado() >= MAX_CABLEADO) {
            throw new IllegalArgumentException("Limite de cableado alcanzado");

        } else {
            implemento.setEstado("EN BODEGA");
        }
    }
    public Implementos buscarImplemento(String codigo) {
        codigo = codigo.toUpperCase();

        for (Implementos implemento : implementos) {
            if (implemento.getCodigo().equals(codigo)) {
                return implemento;
            }
        }

        throw new IllegalArgumentException("Implemento no encontrado");
    }
}
