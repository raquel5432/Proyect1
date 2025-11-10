package vampirewargame.tablero;

import vampirewargame.piezas.Piezas;

public class Casillas {
    public Piezas pieza;

    public boolean estaVacia(){ return pieza == null; }

    @Override
    public String toString(){
        if (pieza == null) return "[ ]";
        return "[" + pieza.getNombre().charAt(0) + "]";
    }
}
