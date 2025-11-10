package proyecto1;

import java.util.Calendar;

public class Player {
    public String usuario;
    public String contraseña;
    public int puntaje;
    private Calendar fecha;
    public boolean actividad;

    public Player(String usuario, String contraseña) {
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.puntaje = 0;
        this.fecha = Calendar.getInstance();
        this.actividad = true;
    }

    public String getFecha() {
        int dia = fecha.get(Calendar.DAY_OF_MONTH);
        int mes = fecha.get(Calendar.MONTH) + 1;
        int año = fecha.get(Calendar.YEAR);
        int hora = fecha.get(Calendar.HOUR_OF_DAY);
        int min = fecha.get(Calendar.MINUTE);

        return dia + "/" + mes + "/" + año + " " + hora + ":" + (min < 10 ? "0" + min : min);
    }

    @Override
    public String toString(){
        return usuario + " (" + puntaje + " pts)";
    }
}
