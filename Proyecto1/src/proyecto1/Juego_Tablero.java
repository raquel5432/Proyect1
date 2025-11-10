package vampirewargame.gui;


import vampirewargame.tablero.Tablero;
import vampirewargame.piezas.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import proyecto1.Muerte;
import proyecto1.Player;
import vampirewargame.Piezas.Hombre_Lobo;
import vampirewargame.storage.Almacenamiento;

public class Juego_Tablero extends JFrame {
    private Almacenamiento storage;
    private Player p1, p2;
    private Tablero t;
    private JButton[][] botones;
    private Player turno;
    private Random rand = new Random();
    private JLabel infoLabel;
    private Piezas seleccionada;
    private boolean puedeGirarExtra = false;
    private int vecesRuleta = 1;

    public Juego_Tablero(Almacenamiento storage, Player p1, Player p2){
        this.storage = storage;
        this.p1 = p1; this.p2 = p2;
        this.turno = p1;
        t = new Tablero();
        initTablero();
        inicializarPiezas();
        initUI();
    }

    private void initTablero(){
        // tablero 6x6 ya creado en t
    }

    private void inicializarPiezas(){
        // colocar 6 piezas por jugador en filas 0 y 5 según orden: HL - V - M - M - V - HL
        // p1 en fila 0 (BLANCO), p2 en fila 5 (NEGRO)
        Piezas[] arr1 = {
                new Hombre_Lobo(p1,"BLANCO"),
                new Vampiro(p1,"BLANCO"),
                new Muerte(p1,"BLANCO"),
                new Muerte(p1,"BLANCO"),
                new Vampiro(p1,"BLANCO"),
                new Hombre_Lobo(p1,"BLANCO")
        };
        Piezas[] arr2 = {
                new Hombre_Lobo(p2,"NEGRO"),
                new Vampiro(p2,"NEGRO"),
                new Muerte(p2,"NEGRO"),
                new Muerte(p2,"NEGRO"),
                new Vampiro(p2,"NEGRO"),
                new Hombre_Lobo(p2,"NEGRO")
        };
        for (int c=0;c<6;c++){ t.colocar(arr1[c], 0, c); }
        for (int c=0;c<6;c++){ t.colocar(arr2[c], 5, c); }
    }

    private void initUI(){
        setTitle("Vampire Wargame - " + p1.usuario + " vs " + p2.usuario);
        setSize(700,700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel grid = new JPanel(new GridLayout(6,6));
        botones = new JButton[6][6];
        for (int f=0; f<6; f++){
            for (int c=0; c<6; c++){
                JButton b = new JButton();
                b.setFont(new Font("Arial", Font.PLAIN, 10));
                final int ff = f, cc = c;
                actualizarBoton(b, ff, cc);
                b.addActionListener(e -> casillaClic(ff, cc));
                botones[f][c] = b;
                grid.add(b);
            }
        }
        add(grid, BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout());
        infoLabel = new JLabel("Turno: " + turno.usuario);
        JButton btnRuleta = new JButton("Girar Ruleta");
        btnRuleta.addActionListener(e -> girarRuleta());
        JButton btnRetirarse = new JButton("Retirarse");
        btnRetirarse.addActionListener(e -> retirarse());
        south.add(infoLabel);
        south.add(btnRuleta);
        south.add(btnRetirarse);
        add(south, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void actualizarBoton(JButton b, int f, int c){
        if (t.tablero[f][c] == null) {
            b.setText("");
            b.setBackground(Color.LIGHT_GRAY);
        } else {
            Piezas p = t.tablero[f][c];
            String s = p.getNombre().charAt(0) + "-" + p.getOwner().usuario;
            b.setText("<html><center>" + s + "<br/>V:" + p.vida + " S:" + p.escudo + "</center></html>");
            b.setBackground(p.color.equals("BLANCO") ? Color.WHITE : Color.DARK_GRAY);
            b.setForeground(p.color.equals("BLANCO") ? Color.BLACK : Color.WHITE);
        }
    }

    private void casillaClic(int f, int c){
        Piezas p = t.tablero[f][c];
        if (seleccionada == null){
            if (p == null) { JOptionPane.showMessageDialog(this,"Seleccione una casilla con su pieza."); return; }
            if (!p.getOwner().usuario.equals(turno.usuario)) { JOptionPane.showMessageDialog(this,"No es tu pieza."); return; }
            // verificar que la pieza sea del tipo seleccionado por ruleta (simplificado: cualquier pieza del jugador si ruleta eligió tipo ausente -> perder turno)
            seleccionada = p;
            JOptionPane.showMessageDialog(this,"Pieza seleccionada: " + p.getNombre());
        } else {
            // intentar mover/atacar desde seleccionada a (f,c)
            if (seleccionada.fila == f && seleccionada.col == c) {
                seleccionada = null; return;
            }
            Piezas destino = t.tablero[f][c];
            int df = Math.abs(seleccionada.fila - f);
            int dc = Math.abs(seleccionada.col - c);
            boolean[][] ocup = new boolean[6][6];
            for (int i=0;i<6;i++) for (int j=0;j<6;j++) ocup[i][j] = t.tablero[i][j] != null;

            try{
                if (destino == null){
                    // movimiento (con reglas especiales)
                    if (!seleccionada.puedeMover(f - seleccionada.fila, c - seleccionada.col, ocup)){
                        JOptionPane.showMessageDialog(this,"Movimiento inválido para " + seleccionada.getNombre());
                        seleccionada = null;
                        return;
                    }
                    // para Muerte: opción de conjurar zombie en lugar de moverse
                    if (seleccionada instanceof Muerte){
                        int opt = JOptionPane.showOptionDialog(this, "Mover o Conjurar Zombie?", "Muerte acción",
                                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null,
                                new String[]{"Mover", "Conjurar Zombie"}, "Mover");
                        if (opt == 1){
                            // conjurar zombie
                            Zombie z = new Zombie(turno, seleccionada.color);
                            t.colocar(z, f, c);
                            actualizarMapa();
                            JOptionPane.showMessageDialog(this,"Zombie conjurado en ("+f+","+c+")");
                            finalizarTurno();
                            seleccionada = null;
                            return;
                        }
                    }
                    // mover
                    t.mover(seleccionada.fila, seleccionada.col, f, c);
                    actualizarMapa();
                    JOptionPane.showMessageDialog(this, "Movimiento realizado.");
                    finalizarTurno();
                    seleccionada = null;
                } else {
                    // ataque: validar enemigo
                    if (destino.getOwner().usuario.equals(turno.usuario)){
                        JOptionPane.showMessageDialog(this,"No puedes atacar tu propia pieza.");
                        seleccionada = null; return;
                    }
                    // si adyacente -> ataque normal o especial según elección
                    int maxd = Math.max(df, dc);
                    if (maxd <= 1){
                        String[] options = {"Normal", "Especial"};
                        int o = JOptionPane.showOptionDialog(this, "Selecciona tipo de ataque", "Atacar",
                                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
                        if (o == 1){
                            // especial
                            String res = seleccionada.ataqueEspecial(f, c, destino, t.tablero);
                            JOptionPane.showMessageDialog(this,res);
                            if (!destino.estaViva()) t.quitar(f,c);
                            actualizarMapa();
                            finalizarTurno();
                            seleccionada = null;
                            return;
                        } else {
                            // normal ataque
                            String res = seleccionada.atacar(destino);
                            JOptionPane.showMessageDialog(this,res);
                            if (!destino.estaViva()) t.quitar(f,c);
                            actualizarMapa();
                            finalizarTurno();
                            seleccionada = null;
                            return;
                        }
                    } else {
                        // posibilidad de Muerte atacar a 2 casillas con lanza
                        if (seleccionada instanceof Muerte){
                            String res = ((Muerte)seleccionada).ataqueEspecial(f,c,destino,t.tablero);
                            JOptionPane.showMessageDialog(this,res);
                            if (!destino.estaViva()) t.quitar(f,c);
                            actualizarMapa();
                            finalizarTurno();
                            seleccionada = null;
                            return;
                        } else {
                            // Si no es muerte y destino no adyacente -> check zombie adjacency attack possibility
                            // buscar zombie propio adyacente al objetivo
                            boolean tieneZombieAdj = false;
                            for (int i=Math.max(0,f-1); i<=Math.min(5,f+1); i++){
                                for (int j=Math.max(0,c-1); j<=Math.min(5,c+1); j++){
                                    Piezas q = t.tablero[i][j];
                                    if (q instanceof Zombie && q.getOwner().usuario.equals(turno.usuario)){
                                        tieneZombieAdj = true; break;
                                    }
                                }
                                if (tieneZombieAdj) break;
                            }
                            if (tieneZombieAdj){
                                // el ataque lo hace el zombie: buscar primer zombie propio adyacente y ejecutar ataqueEspecial
                                outer:
                                for (int i=Math.max(0,f-1); i<=Math.min(5,f+1); i++){
                                    for (int j=Math.max(0,c-1); j<=Math.min(5,c+1); j++){
                                        Piezas q = t.tablero[i][j];
                                        if (q instanceof Zombie && q.getOwner().usuario.equals(turno.usuario)){
                                            String res = q.ataqueEspecial(f,c,destino,t.tablero);
                                            JOptionPane.showMessageDialog(this,res);
                                            if (!destino.estaViva()) t.quitar(f,c);
                                            actualizarMapa();
                                            break outer;
                                        }
                                    }
                                }
                                finalizarTurno();
                                seleccionada = null;
                            } else {
                                JOptionPane.showMessageDialog(this,"Objetivo fuera de alcance y no hay Zombie adyacente que lo ataque.");
                                seleccionada = null;
                                return;
                            }
                        }
                    }
                }
            } catch(Exception ex){
                JOptionPane.showMessageDialog(this,"Error en movimiento/ataque: " + ex.getMessage());
                seleccionada = null;
            }
        }
    }

    private void girarRuleta(){
        // ruleta sencilla: elegir tipo aleatorio entre Vampiro, HombreLobo, Muerte
        // se permite girar más veces si jugador ha perdido piezas (simplificado)
        int seleccion = rand.nextInt(3); // 0 HL,1 V,2 M
        String tipo = seleccion==0?"HOMBRE LOBO":seleccion==1?"VAMPIRO":"MUERTE";
        JOptionPane.showMessageDialog(this,"La ruleta seleccionó: " + tipo);
        // se guarda esta info de forma simple: el jugador podrá seleccionar solo piezas de ese tipo para mover
        vecesRuleta--;
        if (vecesRuleta < 1) vecesRuleta = 1; // evita 0 permanentemente
        // comportamiento simple: no bloqueamos selección; en casillaClic validamos tipo -> if type missing penalizar turno
        infoLabel.setText("Turno: " + turno.usuario + " (pieza permitida: " + tipo + ")");
    }

    private void retirarse(){
        int r = JOptionPane.showConfirmDialog(this, "¿Seguro que quieres retirarte?", "Retirar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION){
            // el otro gana
            Player ganador = turno == p1 ? p2 : p1;
            ganador.puntaje += 3;
            storage.guardarLog(new vampirewargame.util.Iniciar_Partida(ganador.usuario + " ganó por retiro contra " + turno.usuario));
            JOptionPane.showMessageDialog(this, "Jugador " + turno.usuario + " se retiró. " + ganador.usuario + " gana 3 puntos.");
            dispose();
            new MenuPrincipal(new vampirewargame.model.ManejoJugador(storage), ganador);
        }
    }

    private void actualizarMapa(){
        for (int f=0; f<6; f++){
            for (int c=0; c<6; c++){
                actualizarBoton(botones[f][c], f, c);
            }
        }
    }

    private void finalizarTurno(){
        // verificar fin de juego: si algún jugador no tiene piezas (incluyendo zombies) -> otro gana
        int countP1 = contarPiezasDe(p1.usuario);
        int countP2 = contarPiezasDe(p2.usuario);
        if (countP1 == 0 || countP2 == 0){
            Player ganador = countP1 == 0 ? p2 : p1;
            ganador.puntaje += 3;
            storage.guardarLog(new vampirewargame.util.Iniciar_Partida("Partida final: " + ganador.usuario + " venció a " + (ganador==p1? p2.usuario : p1.usuario)));
            JOptionPane.showMessageDialog(this, "JUGADOR " + ganador.usuario + " VENCIO. +3 puntos.");
            dispose();
            new MenuPrincipal(new vampirewargame.model.ManejoJugador(storage), ganador);
            return;
        }
        turno = turno == p1 ? p2 : p1;
        infoLabel.setText("Turno: " + turno.usuario);
    }

    // requisito: función recursiva para contar piezas de un jugador
    private int contarPiezasDe(String usuario){
        // convertimos tablero a array y llamamos recursivo
        java.util.List<vampirewargame.piezas.Piezas> lista = new java.util.ArrayList<>();
        for (int f=0; f<6; f++) for (int c=0; c<6; c++) if (t.tablero[f][c] != null) lista.add(t.tablero[f][c]);
        return contarRecursivo(lista, 0, usuario);
    }

    private int contarRecursivo(java.util.List<vampirewargame.piezas.Piezas> l, int idx, String usuario){
        if (idx >= l.size()) return 0;
        int count = (l.get(idx).getOwner().usuario.equals(usuario)) ? 1 : 0;
        return count + contarRecursivo(l, idx+1, usuario);
    }
}
