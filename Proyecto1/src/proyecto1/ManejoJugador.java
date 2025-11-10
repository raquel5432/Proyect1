package vampirewargame.model;

import proyecto1.Player;
import vampirewargame.storage.Almacenamiento;
import vampirewargame.util.Reporte_ranking;

public class ManejoJugador {
    private Almacenamiento storage;

    public ManejoJugador(Almacenamiento storage) {
        this.storage = storage;
    }

    public boolean UsuarioExistente(String usuario){
        return storage.usuarioExistente(usuario);
    }

    public boolean AgregarJugador(String usuario, String contraseña){
        if (usuario == null || contraseña == null) return false;
        return storage.agregarPlayer(new Player(usuario, contraseña));
    }

    public Player login(String usuario, String contraseña){
        return (Player) storage.login(usuario, contraseña);
    }

    public Player[] listar(){
        return (Player[]) storage.listarPlayers();
    }

    public boolean eliminarCuenta(String usuario, String contraseña){
        return storage.eliminarPlayer(usuario, contraseña);
    }

    public Almacenamiento getStorage(){ return storage; }

    public Reporte_ranking generarRanking(){
        return new Reporte_ranking((Player[]) storage.listarPlayers());
    }
}
