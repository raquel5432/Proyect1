package vampirewargame.tablero;

import vampirewargame.piezas.Piezas;

public class Tablero {
    public final int FILAS = 6, COLS = 6;
    public Piezas[][] tablero;

    public Tablero(){
        tablero = new Piezas[FILAS][COLS];
    }

    public boolean casillaVacia(int f, int c){
        return tablero[f][c] == null;
    }

    public void colocar(Piezas p, int f, int c){
        tablero[f][c] = p;
        p.fila = f; p.col = c;
    }

    public void mover(int f1, int c1, int f2, int c2){
        Piezas p = tablero[f1][c1];
        tablero[f2][c2] = p;
        tablero[f1][c1] = null;
        if (p != null){ p.fila = f2; p.col = c2; }
    }

    public void quitar(int f, int c){
        Piezas p = tablero[f][c];
        if (p != null){ p.fila = -1; p.col = -1; }
        tablero[f][c] = null;
    }
}
