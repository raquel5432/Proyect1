package vampirewargame.gui;

import vampirewargame.model.ManejoJugador;
import proyecto1.Player;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {
    private JButton btnJugar, btnCuenta, btnReporte, btnLogout;
    private ManejoJugador manejo;
    private Player jugador;

    public MenuPrincipal(ManejoJugador manejo, Player jugador){
        this.manejo = manejo;
        this.jugador = jugador;
        initUI();
    }

    private void initUI(){
        setTitle("Bienvenido a Vampire Wargame - " + jugador.usuario);
        setSize(400,350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4,1,10,10));

        btnJugar = new JButton("1. Jugar Vampire Wargame");
        btnCuenta = new JButton("2. Mi Cuenta");
        btnReporte = new JButton("3. Reportes");
        btnLogout = new JButton("4. Log Out");

        add(btnJugar);
        add(btnCuenta);
        add(btnReporte);
        add(btnLogout);

        btnJugar.addActionListener(e -> {
            // seleccionar oponente
            Player[] players = (Player[]) manejo.listar();
            Player oponente = null;
            for (Player p : players) {
                if (!p.usuario.equals(jugador.usuario)) { oponente = p; break; }
            }
            if (oponente == null) {
                JOptionPane.showMessageDialog(this, "No hay oponentes disponibles. Crear otro player primero.");
                return;
            }
            new Juego_Tablero(manejo.getStorage(), jugador, oponente);
            dispose();
        });
        btnCuenta.addActionListener(e -> verCuenta());
        btnReporte.addActionListener(e -> mostrarReportes());
        btnLogout.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Sesión cerrada. ¡Hasta luego!");
            dispose();
            new MenuInicio(manejo.getStorage());
        });

        setVisible(true);
    }

    private void verCuenta(){
        String info = "Usuario: " + jugador.usuario +
                "\nPuntaje: " + jugador.puntaje +
                "\nFecha ingreso: " + jugador.getFecha() +
                "\nActivo: " + jugador.actividad;
        int opt = JOptionPane.showOptionDialog(this, info, "Mi Cuenta",
                JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null,
                new String[]{"Cambiar Password", "Eliminar mi cuenta", "Cerrar"}, "Cerrar");
        if (opt == 0){
            cambiarPassword();
        } else if (opt == 1){
            eliminarCuenta();
        }
    }

    private void cambiarPassword(){
        String actual = JOptionPane.showInputDialog(this,"Ingrese contraseña actual:");
        if (actual == null) return;
        if (!actual.equals(jugador.contraseña)){
            JOptionPane.showMessageDialog(this,"Contraseña incorrecta.");
            return;
        }
        String nueva = JOptionPane.showInputDialog(this,"Ingrese nueva contraseña (5 caracteres):");
        if (nueva == null) return;
        if (nueva.length() != 5){
            JOptionPane.showMessageDialog(this,"Debe tener exactamente 5 caracteres.");
            return;
        }
        jugador.contraseña = nueva;
        JOptionPane.showMessageDialog(this,"Contraseña cambiada correctamente.");
    }

    private void eliminarCuenta(){
        String actual = JOptionPane.showInputDialog(this,"Confirme su contraseña para eliminar cuenta:");
        if (actual == null) return;
        if (!actual.equals(jugador.contraseña)){
            JOptionPane.showMessageDialog(this,"Contraseña incorrecta.");
            return;
        }
        boolean ok = manejo.eliminarCuenta(jugador.usuario, jugador.contraseña);
        if (ok){
            JOptionPane.showMessageDialog(this,"Cuenta eliminada.");
            dispose();
            new MenuInicio(manejo.getStorage());
        } else {
            JOptionPane.showMessageDialog(this,"No se pudo eliminar la cuenta.");
        }
    }

    private void mostrarReportes(){
        Object r = manejo.generarRanking();
        JOptionPane.showMessageDialog(this, r.getClass());
    }
}
