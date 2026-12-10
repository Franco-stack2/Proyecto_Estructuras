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
        ma.conectar(0, 3, 1);

        //R,N
        ma.conectar(1, 4, 1);
    }

    public String Recordatorio(String tramite) {
        //la funcion permite comprobar si el tramite deposito tiene conexion con seguros si tiene muestra el mensaje
        if (tramite.equals("Depósitos")) {
            if (ma.consultar(0, 3) != 0) {
                return "Recuerde ofrecer: retiro sin tarjeta";
            }
            //la funcion permite comprobar si el tramite retiros tiene conexion con retiros sin tarjeta si tiene muestra el mensaje
        } else if (tramite.equals("Retiros")) {
            if (ma.consultar(1, 4) != 0) {
                return "Recuerde ofrecer: retiros sin tarjeta";
            }
            //la funcion indica que no existe ningun recordatorio para cambio de divisas
        } else if (tramite.equals("Cambio de Divisas")) {
            return null;
        }
        return null;
    }
}
