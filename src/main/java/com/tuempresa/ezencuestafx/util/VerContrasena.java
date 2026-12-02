package com.tuempresa.ezencuestafx.util;

import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;

/**
 * Botón de "ojo" para mostrar u ocultar una contraseña.
 * El PasswordField y el TextField comparten el mismo texto; solo se alterna cuál se ve.
 */
public final class VerContrasena {

    private VerContrasena() { }

    public static void configurar(PasswordField oculto, TextField visible, Button boton) {
        visible.textProperty().bindBidirectional(oculto.textProperty());
        visible.setVisible(false);
        boton.setGraphic(Iconos.ojo());
        boton.setTooltip(new Tooltip("Mostrar contraseña"));
        boton.setFocusTraversable(false);

        boton.setOnAction(e -> {
            boolean mostrar = !visible.isVisible();
            visible.setVisible(mostrar);
            oculto.setVisible(!mostrar);
            boton.setGraphic(mostrar ? Iconos.ojoTachado() : Iconos.ojo());
            boton.getTooltip().setText(mostrar ? "Ocultar contraseña" : "Mostrar contraseña");

            TextField activo = mostrar ? visible : oculto;
            activo.requestFocus();
            activo.positionCaret(activo.getText().length());
        });
    }

    /** El campo que se está viendo en este momento (para mover el foco hacia él). */
    public static TextField campoActivo(PasswordField oculto, TextField visible) {
        return visible.isVisible() ? visible : oculto;
    }
}
