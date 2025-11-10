package vampirewargame.piezas;

import proyecto1.Player;


public abstract class Piezas {
    protected Player owner;
    public String color; // "BLANCO" o "NEGRO"
    protected int ataque; // cuanto quita (espada)
    public int vida;   // corazones
    public int escudo; // shield
    protected String nombre;
    public int fila, col; // posicion en tablero, -1 si no está

    public Piezas(Player owner, String color, String nombre, int ataque, int vida, int escudo) {
        this.owner = owner;
        this.color = color;
        this.nombre = nombre;
        this.ataque = ataque;
        this.vida = vida;
        this.escudo = escudo;
        this.fila = -1; this.col = -1;
    }

    public abstract boolean puedeMover(int df, int dc, boolean[][] ocupadas);
    public abstract String ataqueEspecial(int destF, int destC, Piezas objetivo, Piezas[][] tablero);

    public String atacar(Piezas objetivo){
        if (objetivo == null) return "No hay objetivo.";
        int danio = ataque;
        int antesEscudo = objetivo.escudo;
        int antesVida = objetivo.vida;

        // gastar escudo primero
        int restanteEscudo = objetivo.escudo - danio;
        if (restanteEscudo >= 0) {
            objetivo.escudo = restanteEscudo;
        } else {
            objetivo.escudo = 0;
            int sobrante = -restanteEscudo;
            objetivo.vida = Math.max(0, objetivo.vida - sobrante);
        }

        String res = nombre + " atacó a " + objetivo.nombre + " (escudo: " + antesEscudo + "->" + objetivo.escudo +
                ", vida: " + antesVida + "->" + objetivo.vida + ")";
        if (objetivo.vida == 0) res += " => PIEZA DESTRUIDA.";
        return res;
    }

    public boolean estaViva(){ return vida > 0; }

    public String getNombre() { return nombre; }

    public Player getOwner(){ return owner; }
}
