package com.gemelosgravedad.app;

import com.gemelosgravedad.controlador.ControladorNavegacion;
import com.gemelosgravedad.recursos.GestorSonidos;

import javax.swing.*;

// Punto de entrada de la aplicación.
public final class Main {

    private Main() {

    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException e) {
            System.err.println("No se pudo usar el aspecto del sistema.");
        }

        GestorSonidos.cargarTodos();
        SwingUtilities.invokeLater(ControladorNavegacion::new);
    }
}
