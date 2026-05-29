package mundo;

/**
 * Representa un carro parqueado en el parqueadero.
 */
public class Carro {

    // -----------------------------------------------------------------
    // Atributos
    // -----------------------------------------------------------------

    /** Placa del carro (identificador único) */
    private String placa;

    /** Hora de llegada al parqueadero (entre 6 y 21) */
    private int horaLlegada;

    // -----------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------

    /**
     * Crea un carro con la placa y la hora de llegada indicadas.
     *
     * @param pPlaca       Placa del carro. Debe ser única.
     * @param pHoraLlegada Hora de llegada (6–21).
     */
    public Carro(String pPlaca, int pHoraLlegada) {
        placa       = pPlaca;
        horaLlegada = pHoraLlegada;
    }

    // -----------------------------------------------------------------
    // Métodos
    // -----------------------------------------------------------------

    /** @return La placa del carro. */
    public String darPlaca() {
        return placa;
    }

    /** @return La hora de llegada del carro. */
    public int darHoraLlegada() {
        return horaLlegada;
    }

    /**
     * Indica si este carro tiene la placa dada.
     *
     * @param pPlaca Placa a comparar.
     * @return {@code true} si la placa coincide.
     */
    public boolean tienePlaca(String pPlaca) {
        return placa.equalsIgnoreCase(pPlaca);
    }

    /**
     * Calcula cuántas horas lleva el carro en el parqueadero.
     *
     * @param pHoraActual Hora actual del parqueadero.
     * @return Horas transcurridas desde la llegada.
     */
    public int darTiempoEnParqueadero(int pHoraActual) {
        return pHoraActual - horaLlegada;
    }

    @Override
    public String toString() {
        return "Carro[placa=" + placa + ", horaLlegada=" + horaLlegada + "]";
    }
}
