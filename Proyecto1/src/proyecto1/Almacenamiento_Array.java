package vampirewargame.storage;



import java.util.ArrayList;
import java.util.List;
import proyecto1.Player;
import vampirewargame.util.Iniciar_Partida;

public class Almacenamiento_Array implements Almacenamiento {
    private Player[] jugadores;
    private int cuenta;
    private List<Iniciar_Partida> logs;

    public Almacenamiento_Array(int capacidad){
        jugadores = new Player[capacidad];
        cuenta = 0;
        logs = new ArrayList<>();
    }

    public boolean agregarPlayer(Player p) {
        if (p == null || usuarioExistente(p.usuario) || p.contraseña == null || p.contraseña.length() != 5) return false;
        if (cuenta < jugadores.length) {
            jugadores[cuenta++] = p;
            return true;
        }
        return false;
    }

    @Override
    public boolean eliminarPlayer(String usuario, String contraseña) {
        for (int i = 0; i < cuenta; i++) {
            if (jugadores[i].usuario.equals(usuario) && jugadores[i].contraseña.equals(contraseña)) {
                // shift left
                for (int j = i; j < cuenta - 1; j++) jugadores[j] = jugadores[j+1];
                jugadores[--cuenta] = null;
                return true;
            }
        }
        return false;
    }

    @Override
    public Player login(String usuario, String contraseña) {
        for (int i = 0; i < cuenta; i++) {
            if (jugadores[i].usuario.equals(usuario) && jugadores[i].contraseña.equals(contraseña))
                return jugadores[i];
        }
        return null;
    }

    @Override
    public boolean usuarioExistente(String usuario) {
        if (usuario == null) return false;
        for (int i = 0; i < cuenta; i++) if (jugadores[i].usuario.equals(usuario)) return true;
        return false;
    }

    @Override
    public Player[] listarPlayers() {
        Player[] res = new Player[cuenta];
        System.arraycopy(jugadores, 0, res, 0, cuenta);
        return res;
    }

    public void guardarLog(Iniciar_Partida log) {
        if (log != null) logs.add(0, log); // más reciente primero
    }

    @Override
    public Iniciar_Partida[] obtenerLogsDe(String usuario) {
        return logs.stream().filter(l -> l.contieneJugador(usuario)).toArray(Iniciar_Partida[]::new);
    }

    public boolean agregarPlayer(Object p) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void guardarLog(Object log) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
