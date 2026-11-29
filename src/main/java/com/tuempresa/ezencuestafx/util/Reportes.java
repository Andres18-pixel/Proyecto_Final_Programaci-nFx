package com.tuempresa.ezencuestafx.util;

import com.tuempresa.ezencuestafx.db.Conexion;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

import javax.swing.SwingUtilities;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

/**
 * Genera los reportes de JasperReports (.jrxml de la carpeta "reportes")
 * con los datos de PostgreSQL y los muestra en la ventana JasperViewer,
 * donde se pueden ver, imprimir o guardar como PDF.
 */
public final class Reportes {

    private static final String CARPETA = "/com/tuempresa/ezencuestafx/reportes/";

    private Reportes() { }

    public static void mostrar(String archivoJrxml, Map<String, Object> parametros, String tituloVentana)
            throws JRException, SQLException {
        JasperPrint reporteLleno;
        try (InputStream diseno = Reportes.class.getResourceAsStream(CARPETA + archivoJrxml);
             Connection con = Conexion.obtener()) {
            if (diseno == null) {
                throw new JRException("No se encontró el diseño del reporte: " + archivoJrxml);
            }
            // 1) Compilar el diseño .jrxml   2) Llenarlo con los datos de la base
            JasperReport reporte = JasperCompileManager.compileReport(diseno);
            reporteLleno = JasperFillManager.fillReport(reporte, new HashMap<>(parametros), con);
        } catch (IOException e) {
            throw new JRException("No se pudo leer el diseño del reporte", e);
        }

        // 3) Mostrarlo. JasperViewer es una ventana Swing; "false" evita que cierre toda la app al cerrarla
        SwingUtilities.invokeLater(() -> {
            JasperViewer visor = new JasperViewer(reporteLleno, false);
            visor.setTitle(tituloVentana);
            visor.setVisible(true);
            visor.toFront();
        });
    }
}
