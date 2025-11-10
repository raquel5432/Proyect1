package vampirewargame.storage;

import proyecto1.Player;

import vampirewargame.util.Iniciar_Partida;


public interface Almacenamiento {
    boolean agregarPlayer(Player p);
    boolean eliminarPlayer(String usuario, String contraseña);
    Player login(String usuario, String contraseña);
    boolean usuarioExistente(String usuario);
    Player[] listarPlayers();
    void guardarLog(Iniciar_Partida log);
    Iniciar_Partida[] obtenerLogsDe(String usuario);
}
