package com.tuempresa.ezencuestafx.util;

import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.ParallelTransition;
import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.stage.Popup;
import javafx.stage.Window;
import javafx.util.Duration;

/** Animaciones reutilizables para que la interfaz se sienta más fluida. */
public final class Animaciones {

    private Animaciones() { }

    /** El nodo aparece desvaneciéndose y subiendo un poco. */
    public static void aparecer(Node nodo, double retrasoMs) {
        nodo.setOpacity(0);
        nodo.setTranslateY(18);

        FadeTransition fade = new FadeTransition(Duration.millis(420), nodo);
        fade.setFromValue(0);
        fade.setToValue(1);

        TranslateTransition subir = new TranslateTransition(Duration.millis(420), nodo);
        subir.setFromY(18);
        subir.setToY(0);
        subir.setInterpolator(Interpolator.EASE_OUT);

        ParallelTransition animacion = new ParallelTransition(fade, subir);
        animacion.setDelay(Duration.millis(retrasoMs));
        animacion.play();
    }

    /** Solo un desvanecimiento de entrada (para ventanas completas). */
    public static void fundidoEntrada(Node nodo, double duracionMs) {
        nodo.setOpacity(0);
        FadeTransition fade = new FadeTransition(Duration.millis(duracionMs), nodo);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();
    }

    /** El nodo se encoge y desvanece; al terminar se ejecuta la acción indicada. */
    public static void desaparecer(Node nodo, Runnable alTerminar) {
        FadeTransition fade = new FadeTransition(Duration.millis(220), nodo);
        fade.setToValue(0);

        ScaleTransition encoger = new ScaleTransition(Duration.millis(220), nodo);
        encoger.setToX(0.94);
        encoger.setToY(0.94);

        ParallelTransition animacion = new ParallelTransition(fade, encoger);
        animacion.setOnFinished(e -> alTerminar.run());
        animacion.play();
    }

    /** Sacude el nodo de lado a lado (por ejemplo, cuando la contraseña es incorrecta). */
    public static void sacudir(Node nodo) {
        TranslateTransition sacudida = new TranslateTransition(Duration.millis(55), nodo);
        sacudida.setFromX(0);
        sacudida.setByX(10);
        sacudida.setCycleCount(6);
        sacudida.setAutoReverse(true);
        sacudida.setOnFinished(e -> nodo.setTranslateX(0));
        sacudida.play();
    }

    /** Pequeño "latido" para llamar la atención sobre un cambio (ej. el contador de preguntas). */
    public static void resaltar(Node nodo) {
        ScaleTransition crecer = new ScaleTransition(Duration.millis(140), nodo);
        crecer.setToX(1.15);
        crecer.setToY(1.15);
        ScaleTransition volver = new ScaleTransition(Duration.millis(160), nodo);
        volver.setToX(1);
        volver.setToY(1);
        new SequentialTransition(crecer, volver).play();
    }

    /** El nodo crece un poquito con el mouse encima y se "hunde" al hacer clic. */
    public static void efectoHover(Node nodo) {
        efectoHover(nodo, 1.03);
    }

    public static void efectoHover(Node nodo, double escala) {
        if (nodo.getProperties().containsKey("ez-hover")) {
            return; // ya tiene el efecto
        }
        nodo.getProperties().put("ez-hover", true);

        ScaleTransition escalar = new ScaleTransition(Duration.millis(110), nodo);
        nodo.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> animarEscala(escalar, escala));
        nodo.addEventHandler(MouseEvent.MOUSE_EXITED, e -> animarEscala(escalar, 1));
        nodo.addEventHandler(MouseEvent.MOUSE_PRESSED, e -> animarEscala(escalar, 0.95));
        nodo.addEventHandler(MouseEvent.MOUSE_RELEASED, e -> animarEscala(escalar, nodo.isHover() ? escala : 1));
    }

    private static void animarEscala(ScaleTransition escalar, double valor) {
        escalar.stop();
        escalar.setToX(valor);
        escalar.setToY(valor);
        escalar.playFromStart();
    }

    /** Aplica el efecto de hover/clic a todos los botones que haya dentro de la pantalla. */
    public static void efectoEnBotones(Parent raiz) {
        for (Node boton : raiz.lookupAll(".button")) {
            efectoHover(boton);
        }
    }

    /**
     * Notificación flotante que sube desde abajo de la ventana y se desvanece sola.
     * @param tipo "exito", "error" o "info"
     */
    public static void notificar(Window ventana, String mensaje, String tipo) {
        if (ventana == null || !ventana.isShowing()) {
            return;
        }
        String color = switch (tipo) {
            case "exito" -> "#16A34A";
            case "error" -> "#DC2626";
            default -> "#2563EB";
        };
        Label etiqueta = new Label(mensaje);
        etiqueta.setWrapText(true);
        etiqueta.setMaxWidth(460);
        etiqueta.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-font-size: 13px;"
                + " -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 20;"
                + " -fx-effect: dropshadow(gaussian, rgba(15,23,42,0.35), 14, 0.2, 0, 4);");
        etiqueta.setOpacity(0);

        Popup popup = new Popup();
        popup.getContent().add(etiqueta);
        popup.show(ventana);
        popup.setX(ventana.getX() + (ventana.getWidth() - popup.getWidth()) / 2);
        popup.setY(ventana.getY() + ventana.getHeight() - popup.getHeight() - 40);

        FadeTransition entrar = new FadeTransition(Duration.millis(250), etiqueta);
        entrar.setToValue(1);
        TranslateTransition subir = new TranslateTransition(Duration.millis(250), etiqueta);
        subir.setFromY(20);
        subir.setToY(0);
        subir.setInterpolator(Interpolator.EASE_OUT);

        PauseTransition espera = new PauseTransition(Duration.seconds(2.6));

        FadeTransition salir = new FadeTransition(Duration.millis(400), etiqueta);
        salir.setToValue(0);
        salir.setOnFinished(e -> popup.hide());

        new SequentialTransition(new ParallelTransition(entrar, subir), espera, salir).play();
    }

    /** Agrega una clase de estilo por un momento (por ejemplo, borde rojo o verde) y luego la quita. */
    public static void marcarTemporalmente(Node nodo, String claseCss, double retrasoMs, double duracionMs) {
        PauseTransition antes = new PauseTransition(Duration.millis(retrasoMs));
        antes.setOnFinished(e -> {
            if (!nodo.getStyleClass().contains(claseCss)) {
                nodo.getStyleClass().add(claseCss);
            }
            resaltarSuave(nodo);
        });
        PauseTransition durante = new PauseTransition(Duration.millis(duracionMs));
        durante.setOnFinished(e -> nodo.getStyleClass().remove(claseCss));
        new SequentialTransition(antes, durante).play();
    }

    /** Un "latido" muy leve, para tarjetas grandes. */
    public static void resaltarSuave(Node nodo) {
        ScaleTransition crecer = new ScaleTransition(Duration.millis(150), nodo);
        crecer.setToX(1.02);
        crecer.setToY(1.02);
        ScaleTransition volver = new ScaleTransition(Duration.millis(170), nodo);
        volver.setToX(1);
        volver.setToY(1);
        new SequentialTransition(crecer, volver).play();
    }

    /** Sacude un campo de texto y lo pone en rojo un momento (dato que falta). */
    public static void errorEnCampo(Node campo) {
        sacudir(campo);
        marcarTemporalmente(campo, "campo-error", 0, 1500);
        campo.requestFocus();
    }

    /** Movimiento suave e infinito de ida y vuelta (fondo decorativo del login). */
    public static void flotar(Node nodo, double desplazamientoX, double desplazamientoY, double segundos) {
        TranslateTransition flotar = new TranslateTransition(Duration.seconds(segundos), nodo);
        flotar.setByX(desplazamientoX);
        flotar.setByY(desplazamientoY);
        flotar.setAutoReverse(true);
        flotar.setCycleCount(Timeline.INDEFINITE);
        flotar.setInterpolator(Interpolator.EASE_BOTH);
        flotar.play();
    }
}
