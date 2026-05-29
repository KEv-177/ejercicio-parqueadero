package mundo;

import java.util.ArrayList;

/**
 * Administra el parqueadero de 40 puestos.
 */
public class Parqueadero {

    // -----------------------------------------------------------------
    // Constantes
    // -----------------------------------------------------------------

    public static final int    TAMANO             = 40;
    public static final int    NO_HAY_PUESTO      = -1;
    public static final int    CARRO_NO_EXISTE    = -3;
    public static final int    CARRO_YA_EXISTE    = -4;
    public static final int    HORA_INICIAL       = 6;
    public static final int    HORA_CIERRE        = 20;
    public static final int    TARIFA_INICIAL      = 1200;
    public static final int    PARQUEADERO_CERRADO = -2;

    // -----------------------------------------------------------------
    // Atributos
    // -----------------------------------------------------------------

    /** Arreglo de 40 puestos */
    private Puesto[] puestos;

    /** Tarifa por hora */
    private int tarifa;

    /** Dinero recaudado */
    private int caja;

    /** Hora actual del parqueadero */
    private int horaActual;

    /** Indica si el parqueadero está abierto */
    private boolean abierto;

    // -----------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------

    public Parqueadero() {
        puestos     = new Puesto[TAMANO];
        tarifa      = TARIFA_INICIAL;
        caja        = 0;
        horaActual  = HORA_INICIAL;
        abierto     = true;

        for (int i = 0; i < TAMANO; i++) {
            puestos[i] = new Puesto(i + 1);
        }
    }

    // -----------------------------------------------------------------
    // Métodos de consulta básicos
    // -----------------------------------------------------------------

    /** @return La hora actual del parqueadero. */
    public int darHoraActual() {
        return horaActual;
    }

    /** @return El valor acumulado en caja. */
    public int darMontoCaja() {
        return caja;
    }

    /** @return La tarifa por hora. */
    public int darTarifa() {
        return tarifa;
    }

    /** @return {@code true} si el parqueadero está abierto. */
    public boolean estaAbierto() {
        return abierto;
    }

    /**
     * Indica si el puesto con el número dado está ocupado.
     *
     * @param pNumeroPuesto Número de puesto (1-based).
     * @return {@code true} si el puesto tiene un carro.
     */
    public boolean estaOcupado(int pNumeroPuesto) {
        return puestos[pNumeroPuesto - 1].estaOcupado();
    }

    /**
     * Devuelve la placa del carro en el puesto indicado.
     *
     * @param pNumeroPuesto Número de puesto (1-based).
     * @return Placa del carro o null si el puesto está libre.
     */
    public String darPlacaCarro(int pNumeroPuesto) {
        Carro c = puestos[pNumeroPuesto - 1].darCarro();
        return c == null ? null : c.darPlaca();
    }

    // -----------------------------------------------------------------
    // Requerimiento 1 – Ingresar un carro
    // -----------------------------------------------------------------

    /**
     * Ingresa un carro al parqueadero.
     *
     * @param pCarro Carro que desea ingresar.
     * @return Número del puesto asignado, PARQUEADERO_CERRADO si está
     *         cerrado, NO_HAY_PUESTO si no hay espacio, o
     *         CARRO_YA_EXISTE si ya hay un carro con esa placa.
     */
    public int entrarCarro(Carro pCarro) {
        if (!abierto) return PARQUEADERO_CERRADO;

        // Verificar placa duplicada
        if (buscarPuestoCarro(pCarro.darPlaca()) != NO_HAY_PUESTO) {
            return CARRO_YA_EXISTE;
        }

        int puesto = buscarPuestoLibre();
        if (puesto == NO_HAY_PUESTO) return NO_HAY_PUESTO;

        puestos[puesto].parquearCarro(pCarro);
        return puesto + 1; // número 1-based
    }

    // -----------------------------------------------------------------
    // Requerimiento 2 – Dar salida a un carro
    // -----------------------------------------------------------------

    /**
     * Saca un carro del parqueadero y cobra la tarifa.
     *
     * @param pPlaca Placa del carro a retirar.
     * @return Monto cobrado, o CARRO_NO_EXISTE si la placa no se encontró.
     */
    public int sacarCarro(String pPlaca) {
        int indice = buscarPuestoCarro(pPlaca);
        if (indice == NO_HAY_PUESTO) return CARRO_NO_EXISTE;

        Carro c      = puestos[indice].darCarro();
        int   horas  = horaActual - c.darHoraLlegada();
        if (horas <= 0) horas = 1; // mínimo 1 hora

        int cobro = horas * tarifa;
        caja += cobro;
        puestos[indice].sacarCarro();
        return cobro;
    }

    // -----------------------------------------------------------------
    // Requerimiento 3 – Ingresos del parqueadero
    // -----------------------------------------------------------------

    /** @return El total recaudado en caja. */
    public int darIngresos() {
        return caja;
    }

    // -----------------------------------------------------------------
    // Requerimiento 4 – Puestos disponibles
    // -----------------------------------------------------------------

    /** @return Cantidad de puestos sin carro. */
    public int calcularPuestosLibres() {
        int libres = 0;
        for (Puesto p : puestos) {
            if (!p.estaOcupado()) libres++;
        }
        return libres;
    }

    // -----------------------------------------------------------------
    // Requerimiento 5 – Avanzar el reloj
    // -----------------------------------------------------------------

    /** Avanza el reloj una hora. Si llega a HORA_CIERRE cierra el parqueadero. */
    public void avanzarHora() {
        if (horaActual < HORA_CIERRE) {
            horaActual++;
        }
        if (horaActual >= HORA_CIERRE) {
            abierto = false;
        }
    }

    // -----------------------------------------------------------------
    // Requerimiento 6 – Cambiar tarifa
    // -----------------------------------------------------------------

    /**
     * Cambia la tarifa por hora del parqueadero.
     *
     * @param pNuevaTarifa Nueva tarifa (debe ser positiva).
     */
    public void cambiarTarifa(int pNuevaTarifa) {
        if (pNuevaTarifa > 0) tarifa = pNuevaTarifa;
    }

    // -----------------------------------------------------------------
    // Métodos auxiliares privados
    // -----------------------------------------------------------------

    /**
     * Busca el primer puesto libre.
     *
     * @return Índice (0-based) del puesto libre, o NO_HAY_PUESTO.
     */
    private int buscarPuestoLibre() {
        for (int i = 0; i < TAMANO; i++) {
            if (!puestos[i].estaOcupado()) return i;
        }
        return NO_HAY_PUESTO;
    }

    /**
     * Busca el índice del puesto que contiene el carro con la placa dada.
     *
     * @param pPlaca Placa a buscar.
     * @return Índice (0-based) del puesto, o NO_HAY_PUESTO.
     */
    private int buscarPuestoCarro(String pPlaca) {
        for (int i = 0; i < TAMANO; i++) {
            if (puestos[i].tieneCarroConPlaca(pPlaca)) return i;
        }
        return NO_HAY_PUESTO;
    }

    // -----------------------------------------------------------------
    // Punto 2.1 – Tiempo promedio de los carros en el parqueadero
    // -----------------------------------------------------------------

    /**
     * Calcula el tiempo promedio que llevan los carros en el parqueadero.
     *
     * @return Promedio en horas, o 0 si no hay ningún carro.
     */
    public double darTiempoPromedio() {
        int totalTiempo = 0;
        int cantCarros  = 0;

        for (Puesto p : puestos) {
            if (p.estaOcupado()) {
                totalTiempo += p.darCarro().darTiempoEnParqueadero(horaActual);
                cantCarros++;
            }
        }

        return cantCarros == 0 ? 0 : (double) totalTiempo / cantCarros;
    }

    // -----------------------------------------------------------------
    // Punto 2.2 – Carro con más horas en el parqueadero
    // -----------------------------------------------------------------

    /**
     * Retorna el carro que lleva más horas en el parqueadero.
     * Si dos carros tienen el mismo tiempo se retorna el primero encontrado.
     *
     * @return El carro con más horas, o null si no hay ninguno.
     */
    public Carro darCarroMasHoras() {
        Carro carroMas   = null;
        int   maxTiempo  = -1;

        for (Puesto p : puestos) {
            if (p.estaOcupado()) {
                int tiempo = p.darCarro().darTiempoEnParqueadero(horaActual);
                if (tiempo > maxTiempo) {
                    maxTiempo = tiempo;
                    carroMas  = p.darCarro();
                }
            }
        }

        return carroMas;
    }

    // -----------------------------------------------------------------
    // Punto 2.3 – ¿Hay carro con más de 8 horas?
    // -----------------------------------------------------------------

    /**
     * Indica si algún carro lleva más de 8 horas parqueado.
     *
     * @return {@code true} si existe al menos un carro con más de 8 horas.
     */
    public boolean hayCarroMasDeOchoHoras() {
        for (Puesto p : puestos) {
            if (p.estaOcupado()) {
                if (p.darCarro().darTiempoEnParqueadero(horaActual) > 8) {
                    return true;
                }
            }
        }
        return false;
    }

    // -----------------------------------------------------------------
    // Punto 2.4 – Carros con más de 3 horas
    // -----------------------------------------------------------------

    /**
     * Retorna todos los carros que llevan más de tres horas parqueados.
     *
     * @return ArrayList de carros (puede estar vacío).
     */
    public ArrayList<Carro> darCarrosMasDeTresHorasParqueados() {
        ArrayList<Carro> resultado = new ArrayList<>();

        for (Puesto p : puestos) {
            if (p.estaOcupado()) {
                if (p.darCarro().darTiempoEnParqueadero(horaActual) > 3) {
                    resultado.add(p.darCarro());
                }
            }
        }

        return resultado;
    }

    // -----------------------------------------------------------------
    // Punto 2.5 – ¿Hay dos carros con la misma placa?
    // -----------------------------------------------------------------

    /**
     * Verifica si hay dos carros con la misma placa (no debería ocurrir
     * en condiciones normales, pero se revisa por seguridad).
     *
     * @return {@code true} si se detectan placas duplicadas.
     */
    public boolean hayCarrosPlacaIgual() {
        for (int i = 0; i < TAMANO; i++) {
            if (!puestos[i].estaOcupado()) continue;
            String placaI = puestos[i].darCarro().darPlaca();

            for (int j = i + 1; j < TAMANO; j++) {
                if (puestos[j].estaOcupado()) {
                    if (puestos[j].darCarro().darPlaca().equalsIgnoreCase(placaI)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // -----------------------------------------------------------------
    // Punto 3.1 – Contar carros con placa que comienza con "PB"
    // -----------------------------------------------------------------

    /**
     * Cuenta los carros cuya placa comienza con "PB" (sin distinguir
     * mayúsculas/minúsculas).
     *
     * @return Cantidad de carros con placa que empieza por "PB".
     */
    public int contarCarrosQueComienzanConPlacaPB() {
        int contador = 0;

        for (Puesto p : puestos) {
            if (p.estaOcupado()) {
                if (p.darCarro().darPlaca().toUpperCase().startsWith("PB")) {
                    contador++;
                }
            }
        }

        return contador;
    }

    // -----------------------------------------------------------------
    // Punto 3.2 – ¿Hay carro con 24 o más horas?
    // -----------------------------------------------------------------

    /**
     * Indica si algún carro lleva 24 o más horas parqueado.
     *
     * @return {@code true} si existe al menos un carro con ≥ 24 horas.
     */
    public boolean hayCarroCon24Horas() {
        for (Puesto p : puestos) {
            if (p.estaOcupado()) {
                if (p.darCarro().darTiempoEnParqueadero(horaActual) >= 24) {
                    return true;
                }
            }
        }
        return false;
    }

    // -----------------------------------------------------------------
    // Punto 3.3 – metodo1
    // -----------------------------------------------------------------

    /**
     * Retorna un mensaje con la cantidad de carros con placa PB y si
     * hay algún carro parqueado por 24 o más horas.
     *
     * @return Mensaje con el formato especificado.
     */
    public String metodo1() {
        int     cantPB    = contarCarrosQueComienzanConPlacaPB();
        boolean hay24h    = hayCarroCon24Horas();
        String  respuesta = hay24h ? "Sí" : "No";

        return "Cantidad de carros con placa PB: " + cantPB
             + " – Hay carro parqueado por 24 o más horas: " + respuesta + ".";
    }

    // -----------------------------------------------------------------
    // Punto 3.4 – Desocupar el parqueadero
    // -----------------------------------------------------------------

    /**
     * Saca todos los carros del parqueadero sin cobrar tarifa.
     *
     * @return Cantidad de carros retirados.
     */
    public int desocuparParqueadero() {
        int sacados = 0;

        for (Puesto p : puestos) {
            if (p.estaOcupado()) {
                p.sacarCarro();
                sacados++;
            }
        }

        return sacados;
    }

    // -----------------------------------------------------------------
    // Punto 3.5 – metodo2
    // -----------------------------------------------------------------

    /**
     * Desocupa el parqueadero y retorna un mensaje con la cantidad de
     * carros retirados.
     *
     * @return Mensaje con el formato especificado.
     */
    public String metodo2() {
        int sacados = desocuparParqueadero();
        return "Cantidad de carros sacados: " + sacados + ".";
    }
}
