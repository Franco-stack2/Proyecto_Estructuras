/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_estructuras;

/**
 *
 * @author alfar
 */
public class Grafo {

    private MatAdy ma;

    //se declaran los vertices
    private final int Depositos = 0;
    private final int Retiros = 1;
    private final int Cambio = 2;
    private final int Seguro = 3;
    private final int Sin_Tarjeta = 4;

    //se construye el grafo y se establecen las conexiones
    public Grafo() {
        ma = new MatAdy(5);

        //D,S
        ma.conectar(Depositos, Seguro, 1);

        //R,N
        ma.conectar(Retiros, Sin_Tarjeta, 1);
    }

    public String Recordatorio(String tramite) {
        tramite = tramite.trim().toLowerCase();

        //la funcion permite comprobar si el tramite deposito tiene conexion con seguros si tiene muestra el mensaje
        if (tramite.equalsIgnoreCase("Depósitos")||tramite.equalsIgnoreCase("Depositos")) {
            if (ma.consultar(Depositos, Seguro) != 0) {
                return "Recuerde ofrecer: seguros";
            }

            //la funcion permite comprobar si el tramite retiros tiene conexion con retiros sin tarjeta si tiene muestra el mensaje
        } else if (tramite.equalsIgnoreCase("Retiros")) {
            if (ma.consultar(Retiros, Sin_Tarjeta) != 0) {
                return "Recuerde ofrecer: retiro sin tarjeta";
            }

            //la funcion indica que no existe ningun recordatorio para cambio de divisas
        } else if (tramite.equalsIgnoreCase("Cambio de Divisas")) {
            return null;
        }

        return null;
    }
}
