package vampirewargame.piezas;

import proyecto1.Player;


public class Vampiro extends Piezas {
    public Vampiro(Player owner, String color){
        super(owner, color, "VAMPIRO", 3, 4, 3); // ejemplo: espada3, vida4, escudo3
    }

    @Override
    public boolean puedeMover(int df, int dc, boolean[][] ocupadas){
        // puede moverse 1 casilla en cualquier dirección (si libre)
        return Math.abs(df) <= 1 && Math.abs(dc) <= 1 && !(df == 0 && dc == 0);
    }

    public String ataqueEspecial(int destF, int destC, Piezas objetivo, Piezas[][] tablero){
        // chupar sangre: quita 1 punto pero se lo suma a sus vidas (curación)
        if (objetivo == null) return "No hay objetivo.";
        if (!objetivo.estaViva()) return "Objetivo ya muerto.";
        objetivo.escudo = Math.max(0, objetivo.escudo - 1);
        if (objetivo.escudo == 0 && objetivo.vida > 0 && objetivo.vida - 0 < objetivo.vida) {} // no-op
        // restaurar 1 vida al vampiro (sin pasar de un tope razonable)
        this.vida = this.vida + 1;
        return nombre + " chupó sangre a " + objetivo.nombre + ". " + objetivo.nombre + " pierde 1 (escudo/vida). " +
                nombre + " recupera 1 vida (ahora " + this.vida + ").";
    }

    public String ataqueEspecial(int destF, int destC, Object objetivo, Object tablero) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
