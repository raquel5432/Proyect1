package vampirewargame.piezas;

import proyecto1.Player;


public class Muerte extends Piezas {
    public Muerte(Player owner, String color){
        super(owner, color, "MUERTE", 4, 5, 2); // lanza: 2 (half but ignores escudo)
    }

    @Override
    public boolean puedeMover(int df, int dc, boolean[][] ocupadas){
        // puede moverse 1 casilla normal
        return Math.abs(df) <= 1 && Math.abs(dc) <= 1 && !(df ==0 && dc==0);
    }

    public String ataqueEspecial(int destF, int destC, Piezas objetivo, Piezas[][] tablero){
        // lanzallanza: si objetivo está a exactamente 2 casillas en línea y sin obstrucción, quita vida ignorando escudo, da 2 vidas.
        if (objetivo == null) return "No hay objetivo.";
        int df = Math.abs(this.fila - destF), dc = Math.abs(this.col - destC);
        if ((df == 2 && dc == 0) || (df == 0 && dc == 2) || (df == 2 && dc == 2)){
            // quitar vidas ignorando escudo
            int antes = objetivo.vida;
            objetivo.vida = Math.max(0, objetivo.vida - 2);
            String res = nombre + " lanzó lanza a " + objetivo.nombre + " (vida: " + antes + "->" + objetivo.vida + ")";
            if (objetivo.vida == 0) res += " => PIEZA DESTRUIDA.";
            return res;
        } else {
            return "Lanza no disponible (no está a 2 casillas en línea).";
        }
    }

    public String ataqueEspecial(int destF, int destC, Object objetivo, Object tablero) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
