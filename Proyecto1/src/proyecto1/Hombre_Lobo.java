package vampirewargame.Piezas;

import proyecto1.Player;


public class Hombre_Lobo extends Piezas {
    public Hombre_Lobo(Player owner, String color){
        super(owner, color, "HOMBRE LOBO", 5, 4, 5); // ejemplo
    }

    public boolean puedeMover(int df, int dc, boolean[][] ocupadas){
        // puede moverse 1 o 2 casillas en cualquier dirección, pero destino debe estar libre (validado fuera)
        int max = Math.max(Math.abs(df), Math.abs(dc));
        return max == 1 || max == 2;
    }

    public String ataqueEspecial(int destF, int destC, Piezas objetivo, Piezas[][] tablero){
        return nombre + " no tiene ataque especial activo (su especial es moverse hasta 2 casillas).";
    }
}
