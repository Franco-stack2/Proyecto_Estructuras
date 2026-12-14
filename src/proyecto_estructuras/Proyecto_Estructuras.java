/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto_estructuras;

import javax.swing.JOptionPane;

/**
 *
 * @author Usuario
 */
public class Proyecto_Estructuras {

    // Método para mostrar el menú del módulo de tiquetes y gestionar sus opciones
    public static void menuTiquetes(GestorBanco gb) {
        String res;
        do {
            // Muestra la ventana de opciones del módulo de tiquetes
            res = JOptionPane.showInputDialog(" ******* Modulo de tiquetes*******\n"
                    + "1)Crear un tiquete\n2)Atender tiquete en caja\n3)Ver fila\n0)Atras\n"
                    + "ingrese una opcion (0-3)");
            if (res == null) break;
            
            switch (res) {
                case "1":
                    // Llama al método para crear el tiquete en el banco
                    gb.crearTiquete();
                    break;
                case "2":

                    AtencionTiquetes.tiqueteAtendido(gb);
                    break;
                
                case "3":

                    JOptionPane.showMessageDialog(null,gb.mostrarEstadoColas());
                    break;     
                    
                case "0":
                    JOptionPane.showMessageDialog(null, "...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Error opcion no valida");
            }
        } while (!res.equals("0"));
    }

  
    public static void menuReportes(GestorBanco gb) {
        String res;
        do {
            // Muestra la ventana de opciones del módulo de reportes
            res = JOptionPane.showInputDialog(" ******* Modulo de Reportes *******\n"
                    + "1)Caja que atendió mayor cantidad de clientes"
                    + "\n2)Total de clientes atendidos"
                    + "\n3)Caja que tiene mejor tiempo de atención promedio"
                    + "\n4) tiempo promedio de atención en general (todas las cajas)"
                    + "\n5)Tipo de cambio\n0)Atras\n\n"
                    + "ingrese una opcion (0-5)");
            if (res == null) break;
            
            switch (res) {
                case "1":
                    JOptionPane.showMessageDialog(null,AtencionTiquetes.mejorCaja());
                    
                    break;
                case "2":
                    JOptionPane.showMessageDialog(null,"El total de clientes atendidos fue de: "
                            + ""+AtencionTiquetes.obtenerTotalClientesAtendidos(gb));
                    break;
                case "3":
                    JOptionPane.showMessageDialog(null, "La caja con mejor promedio es "
                           +AtencionTiquetes.cajaMejorTiempoPromedio(gb));
                    break;
                case "4":
                    JOptionPane.showMessageDialog(null, "El promedio general de las cajas es de: "
                            +AtencionTiquetes.promedioGeneral(gb));
                    break;
                case "5":
                      WebScraper.Cambio();
                    break;
                     
                case "0":
                    JOptionPane.showMessageDialog(null, "...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Error opcion no valida");
            }
        } while (!res.equals("0"));
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Valida el inicio de sesión antes de arrancar el sistema
        boolean sesion = iniciosesion.iniciarSesion();

        if (!sesion) {
            JOptionPane.showMessageDialog(
                    null,
                    "Complete los datos para iniciar sesion"
            );
            return;
        }
        
  
        GestorBanco gb = new GestorBanco();
        gb.inicializarBanco();

        String res;
        do {
            // Muestra el menú principal del sistema bancario
            res = JOptionPane.showInputDialog(" ******* MENU *******\n"
                    + "1)Menu Tiquetes\n2)Reportes\n0)SALIR\n\n"
                    + "ingrese una opcion (0-2)");
            if (res == null) break;
            
            switch (res) {
                case "1":
              
                    menuTiquetes(gb);
                    break;
                case "2":
      
                    menuReportes(gb);
                    break;
                case "0":
                    JOptionPane.showMessageDialog(null, "Cerrando el programa");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Error opcion no valida");
            }
        } while (!res.equals("0"));
    }
}