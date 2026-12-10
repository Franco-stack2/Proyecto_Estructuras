/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_estructuras;

/**
 *
 * @author alfar
 */
public class MatAdy {

    private int mat[][];

    public MatAdy(int tam) {
        mat = new int[tam][tam];
    }

    public void conectar(int a, int b, int peso) {
        if (a < mat.length && b < mat.length) {
            mat[a][b] = peso;
        }
    }

    public void desconectar(int a, int b) {
        if (a < mat.length && b < mat.length) {
            mat[a][b] = 0;
        }
    }

    public int consultar(int a, int b) {
        if (a >= 0 && b >= 0 && a < mat.length && b < mat.length) {
            return mat[a][b];
        }
        return 0;
    }

    @Override
    public String toString() {
        String r = "Matriz Ady:\n";

        for (int i = 0; i < mat.length; i++) {
            r += "Las conexiones de i= " + i + "  >> ";
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] != 0) {
                    r += "i= " + i + ", j= " + j + " : " + mat[i][j] + " || ";
                }
            }
            r += "\n";
        }

        return r;
    }
}
