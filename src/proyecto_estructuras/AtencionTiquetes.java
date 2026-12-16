package proyecto_estructuras;

import java.time.LocalDateTime;
import javax.swing.JOptionPane;

public class AtencionTiquetes {

    static int P = 0;
    static int A = 0;
    static int N = 0;

    public int getP() {
        return P;
    }

    public int getA() {
        return A;
    }

    public int getN() {
        return N;
    }

    public static void tiqueteAtendido(GestorBanco gestorActual) {

        Caja[] cajas = gestorActual.getCajas();
        Cola colaPreferencial = gestorActual.getColaPreferencial();
        Cola colaRapida = gestorActual.getColaRapida();
        Cola colaNormal = gestorActual.getColaNormal();

        String cajaInput = JOptionPane.showInputDialog("Ingrese el número de caja que finaliza atención:");
        if (cajaInput == "" || cajaInput.trim().isEmpty()) {
            return;
        }

        try {
            int numeroCaja = Integer.parseInt(cajaInput);
            if (numeroCaja < 1 || numeroCaja > cajas.length) {
                JOptionPane.showMessageDialog(null, "ERROR: El número de caja ingresado es incorrecto o no existe.");
                return;
            }

            Caja cajaActual = cajas[numeroCaja - 1];

            Cola colaAsociada = null;
            char tipoCaja = cajaActual.getTipoCaja();

            if (tipoCaja == 'P') {
                colaAsociada = colaPreferencial;

            } else if (tipoCaja == 'A') {
                colaAsociada = colaRapida;

            } else {
                colaAsociada = colaNormal;

            }

            if (!colaAsociada.esVacia()) {
                if (tipoCaja == 'P') {
                    P++;
                } else if (tipoCaja == 'A') {
                    A++;
                } else {
                    N++;
                }
                Tiquete siguienteCliente = colaAsociada.desencolar();

                gestorActual.asignarClienteACaja(cajaActual, siguienteCliente);

                //Consulta el tramite y obtiene el recordatorio
                String recordatorio = gestorActual.Recordatorio(siguienteCliente.getTramite());
                //si existe un recordatorio se muestra
                if (recordatorio != null) {
                    JOptionPane.showMessageDialog(null, recordatorio);
                }

                JOptionPane.showMessageDialog(null,
                        "Siguiente cliente llamado...\n"
                        + "Caja #" + numeroCaja + " ahora atiende a: " + siguienteCliente.getNombre());
                if (cajaActual.estaOcupada()) {
                    Tiquete tiqueteTerminado = cajaActual.getTiqueteActual();

                    gestorActual.registrarEsperaEnCaja(cajaActual);

                    JOptionPane.showMessageDialog(null,
                            "Atención finalizada con éxito para: "
                            + tiqueteTerminado.getNombre());
                    cajaActual.setTiqueteActual(null);
                }
            } else {
                JOptionPane.showMessageDialog(null, "La Caja #" + numeroCaja + " se encuentra ahora libre y en espera.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ERROR: Debe ingresar un valor numérico válido para la caja.");
        }
    }

    public static String mejorCaja() {

        if (P == 0 && A == 0 && N == 0) {
            return "Aún no se han atendido tiquetes.";
        }

        if (P >= A && P >= N) {
            return "La caja con más tiquetes atendidos es la Preferencial (P) con: " + P;
        } else if (A >= P && A >= N) {
            return "La caja con más tiquetes atendidos es la Rápida (A) con: " + A;
        } else {
            return "La caja con más tiquetes atendidos es la Normal con: " + N;

        }

    }

    public static int obtenerTotalClientesAtendidos(GestorBanco gestorActual) {
        int totalGlobal = 0;
        Caja[] cajas = gestorActual.getCajas();

        for (int i = 0; i < cajas.length; i++) {
            totalGlobal += cajas[i].getClientesAtendidos();
        }

        return totalGlobal;
    }

    public static double promedioGeneral(GestorBanco gestor) {
        long totalSegundos = 0;
        int totalClientes = 0;

        for (Caja c : gestor.getCajas()) {
            totalSegundos += c.getSegundosTotalesEspera();
            totalClientes += c.getClientesAtendidos();
        }

        if (totalClientes == 0) {
            return 0;
        }
        return (double) totalSegundos / totalClientes;
    }

    public static String cajaMejorTiempoPromedio(GestorBanco gestor) {
        Caja mejorCaja = null;

        for (Caja c : gestor.getCajas()) {
            if (c.getClientesAtendidos() > 0) {
                if (mejorCaja == null || c.getPromedioTiempo() < mejorCaja.getPromedioTiempo()) {
                    mejorCaja = c;
                }
            }
        }

        if (mejorCaja == null) {
            return "no se puede dar aun porfavor atienda a un cliente";
        }

        return "la Caja #" + mejorCaja.getNumeroCaja() + " tiene el mejor promedio";
    }
}
