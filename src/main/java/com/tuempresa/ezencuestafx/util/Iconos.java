package com.tuempresa.ezencuestafx.util;

import javafx.scene.layout.Region;

/**
 * Íconos vectoriales (lápiz, papelera y agarre para arrastrar).
 * Se dibujan con -fx-shape, así se ven nítidos en cualquier tamaño y su color
 * se controla desde estilos.css (clases .icono, .icono-papelera, etc.).
 * Figuras basadas en Material Icons (licencia Apache 2.0).
 */
public final class Iconos {

    private static final String PAPELERA =
            "M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z";

    private static final String LAPIZ =
            "M3 17.25V21h3.75L17.81 9.94l-3.75-3.75L3 17.25zM20.71 7.04c.39-.39.39-1.02 0-1.41"
                    + "l-2.34-2.34c-.39-.39-1.02-.39-1.41 0l-1.83 1.83 3.75 3.75 1.83-1.83z";

    /** Seis puntos (⠿) que indican "puedes arrastrar esto". */
    private static final String AGARRE =
            "M11 18c0 1.1-.9 2-2 2s-2-.9-2-2 .9-2 2-2 2 .9 2 2zm-2-8c-1.1 0-2 .9-2 2s.9 2 2 2 2-.9 2-2-.9-2-2-2z"
                    + "m0-6c-1.1 0-2 .9-2 2s.9 2 2 2 2-.9 2-2-.9-2-2-2zm6 4c1.1 0 2-.9 2-2s-.9-2-2-2-2 .9-2 2 .9 2 2 2z"
                    + "m0 2c-1.1 0-2 .9-2 2s.9 2 2 2 2-.9 2-2-.9-2-2-2zm0 6c-1.1 0-2 .9-2 2s.9 2 2 2 2-.9 2-2-.9-2-2-2z";

    private static final String OJO =
            "M12 4.5C7 4.5 2.73 7.61 1 12c1.73 4.39 6 7.5 11 7.5s9.27-3.11 11-7.5c-1.73-4.39-6-7.5-11-7.5z"
                    + "M12 17c-2.76 0-5-2.24-5-5s2.24-5 5-5 5 2.24 5 5-2.24 5-5 5zm0-8c-1.66 0-3 1.34-3 3s1.34 3 3 3 3-1.34 3-3-1.34-3-3-3z";

    private static final String OJO_TACHADO =
            "M12 7c2.76 0 5 2.24 5 5 0 .65-.13 1.26-.36 1.83l2.92 2.92c1.51-1.26 2.7-2.89 3.43-4.75"
                    + "-1.73-4.39-6-7.5-11-7.5-1.4 0-2.74.25-3.98.7l2.16 2.16C10.74 7.13 11.35 7 12 7z"
                    + "M2 4.27l2.28 2.28.46.46C3.08 8.3 1.78 10.02 1 12c1.73 4.39 6 7.5 11 7.5 1.55 0 3.03-.3 4.38-.84"
                    + "l.42.42L19.73 22 21 20.73 3.27 3 2 4.27zM7.53 9.8l1.55 1.55c-.05.21-.08.43-.08.65 0 1.66 1.34 3 3 3"
                    + " .22 0 .44-.03.65-.08l1.55 1.55c-.67.33-1.41.53-2.2.53-2.76 0-5-2.24-5-5 0-.79.2-1.53.53-2.2z"
                    + "m4.31-.78l3.15 3.15.02-.16c0-1.66-1.34-3-3-3l-.17.01z";

    private Iconos() { }

    /** Ojo abierto: "mostrar contraseña". */
    public static Region ojo() {
        return crear(OJO, 18, 13, "icono-ojo");
    }

    /** Ojo tachado: "ocultar contraseña". */
    public static Region ojoTachado() {
        return crear(OJO_TACHADO, 18, 16, "icono-ojo");
    }

    public static Region papelera() {
        return crear(PAPELERA, 12, 14, "icono-papelera");
    }

    public static Region lapiz() {
        return crear(LAPIZ, 13, 13, "icono-lapiz");
    }

    public static Region agarre() {
        return crear(AGARRE, 8, 13, "icono-agarre");
    }

    private static Region crear(String figura, double ancho, double alto, String clase) {
        Region icono = new Region();
        icono.setStyle("-fx-shape: \"" + figura + "\";");
        icono.getStyleClass().addAll("icono", clase);
        icono.setMinSize(ancho, alto);
        icono.setPrefSize(ancho, alto);
        icono.setMaxSize(ancho, alto);
        icono.setMouseTransparent(true);
        return icono;
    }
}
