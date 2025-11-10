package vampirewargame.util;

import java.util.Date;

public class Iniciar_Partida {
    private Date fecha;
    private String mensaje;

    public Iniciar_Partida(String mensaje){
        this.fecha = new Date();
        this.mensaje = mensaje;
    }

    public boolean contieneJugador(String usuario){
        return mensaje != null && mensaje.contains(usuario);
    }

    @Override
    public String toString(){
        return fecha + " - " + mensaje;
    }
}
