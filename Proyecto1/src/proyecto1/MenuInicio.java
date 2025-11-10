package vampirewargame.gui;

import vampirewargame.model.ManejoJugador;

import vampirewargame.storage.Almacenamiento;

import javax.swing.*;
import java.awt.*;
import proyecto1.Player;

public class MenuInicio extends JFrame {
    private JButton btnLogin, btnCrear, btnSalir;
    private ManejoJugador manejo;

    public MenuInicio(Almacenamiento almacenamiento){
        this.manejo = new ManejoJugador(almacenamiento);
        initUI();
    }

    private void initUI(){
        setTitle("Menú de Inicio");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3,1,10,10));

        btnLogin = new JButton("1. Login");
        btnCrear = new JButton("2. Crear Player");
        btnSalir = new JButton("3. Salir");

        add(btnLogin);
        add(btnCrear);
        add(btnSalir);

        btnLogin.addActionListener(e -> Login());
        btnCrear.addActionListener(e -> CrearJugador());
        btnSalir.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void Login(){
        try{
            String Usuario = JOptionPane.showInputDialog(this,"Ingrese el nombre de usuario:");
            if (Usuario == null) return;
            String Clave = JOptionPane.showInputDialog(this,"Ingrese la contraseña:");
            if (Clave == null) return;

            Player Jugador = (Player) manejo.login(Usuario, Clave);

            if (Jugador != null){
                JOptionPane.showMessageDialog(this, "Bienvenido: " + Usuario);
                dispose();
                new MenuPrincipal(manejo, Jugador);
            } else {
                JOptionPane.showMessageDialog(this, "Error: Usuario o contraseña incorrectos");
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this, "Error en login: " + ex.getMessage());
        }
    }

    private void CrearJugador(){
        try{
            String Usuario = JOptionPane.showInputDialog(this,"Ingrese un nuevo nombre de usuario:");
            if (Usuario == null) return;
            if (manejo.UsuarioExistente(Usuario)){
                JOptionPane.showMessageDialog(this, "El nombre de usuario ya existe");
                return;
            }
            String Clave = JOptionPane.showInputDialog(this,"Ingrese una contraseña (exactamente 5 caracteres):");
            if (Clave == null) return;
            if (Clave.length() != 5){
                JOptionPane.showMessageDialog(this, "La contraseña debe tener EXACTAMENTE 5 caracteres");
                return;
            }

            boolean JugadorCreado = manejo.AgregarJugador(Usuario, Clave);
            if (JugadorCreado){
                JOptionPane.showMessageDialog(this, "Usuario creado e ingresado correctamente");
                Player Jugador = (Player) manejo.login(Usuario, Clave);
                dispose();
                new MenuPrincipal(manejo, Jugador);
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo crear el usuario");
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this, "Error al crear usuario: " + ex.getMessage());
        }
    }
}
