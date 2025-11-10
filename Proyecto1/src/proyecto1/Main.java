/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto1;

package vampirewargame;

import vampirewargame.gui.MenuInicio;
import vampirewargame.storage.Almacenamiento_Array;

import javax.swing.SwingUtilities;



public class Main {
    public static void main(String[] args){
        // Almacenamiento (implementación de la interfaz)
        Almacenamiento_Array storage = new Almacenamiento_Array(50);
        // Ejecutar UI en el hilo de Swing
        SwingUtilities.invokeLater(() -> new MenuInicio(storage));
    }
}
