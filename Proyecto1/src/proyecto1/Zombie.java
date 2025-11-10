ackage vampirewargame.piezas;

import proyecto1.Player;

public final class Zombie extends Piezas {
    public Zombie(Player owner, String color){
        super(owner, color, "ZOMBIE", 1, 1, 0);
    }

    public boolean puedeMover(int df, int dc, boolean[][] ocupadas){
        // zombies no se mueven
        return false;
    }

    public String ataqueEspecial(int destF, int destC, Piezas objetivo, Piezas[][] tablero){
        // un zombie puede atacar solo si es ordenado por Muerte (la lógica reside en JuegoFrame)
        if (objetivo == null) return "No hay objetivo.";
        int antes = objetivo.vida;
        objetivo.vida = Math.max(0, objetivo.vida - 1);
        String res = "ZOMBIE atacó a " + objetivo.nombre + " (vida: " + antes + "->" + objetivo.vida + ")";
        if (objetivo.vida == 0) res += " => PIEZA DESTRUIDA.";
        return res;
    }

    public String ataqueEspecial(int destF, int destC, Object objetivo, Object tablero) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
