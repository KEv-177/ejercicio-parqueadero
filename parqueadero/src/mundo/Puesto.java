package mundo;

/**
 * Representa un puesto del parqueadero.
 */
public class Puesto {

    // -----------------------------------------------------------------
    // Atributos
    // -----------------------------------------------------------------

    /** Número identificador del puesto (1–40) */
    private int numeroPuesto;

    /** Carro actualmente parqueado; null si el puesto está libre */
    private Carro carro;

    // -----------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------

    /**
     * Crea un puesto con el número indicado y sin carro.
     *
     * @param pNumeroPuesto Número del puesto.
     */
    public Puesto(int pNumeroPuesto) {
        numeroPuesto = pNumeroPuesto;
        carro        = null;
    }

    // -----------------------------------------------------------------
    // Métodos
    // -----------------------------------------------------------------

    /** @return El número de este puesto. */
    public int darNumeroPuesto() {
        return numeroPuesto;
    }

    /** @return El carro parqueado, o null si el puesto está libre. */
    public Carro darCarro() {
        return carro;
    }

    /** @return {@code true} si el puesto no tiene carro. */
    public boolean estaOcupado() {
        return carro != null;
    }

    /**
     * Parquea el carro en este puesto.
     *
     * @param pCarro Carro a parquear.
     */
    public void parquearCarro(Carro pCarro) {
        carro = pCarro;
    }

    /** Retira el carro del puesto (lo deja libre). */
    public void sacarCarro() {
        carro = null;
    }

    /**
     * Indica si el puesto tiene un carro con la placa dada.
     *
     * @param pPlaca Placa a buscar.
     * @return {@code true} si el carro del puesto tiene esa placa.
     */
    public boolean tieneCarroConPlaca(String pPlaca) {
        return carro != null && carro.tienePlaca(pPlaca);
    }

    @Override
    public String toString() {
        return "Puesto " + numeroPuesto + " -> " + (carro == null ? "libre" : carro.darPlaca());
    }
}
