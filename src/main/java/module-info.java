module com.tuempresa.ezencuestafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.apache.poi.ooxml;
    requires java.sql;
    requires org.postgresql.jdbc;
    requires jasperreports;
    requires java.desktop;
    requires com.google.gson;
    requires java.net.http;

    opens com.tuempresa.ezencuestafx to javafx.fxml;
    opens com.tuempresa.ezencuestafx.controller to javafx.fxml;
    opens com.tuempresa.ezencuestafx.model to com.google.gson;

    exports com.tuempresa.ezencuestafx;
    exports com.tuempresa.ezencuestafx.controller;
    exports com.tuempresa.ezencuestafx.model;
    exports com.tuempresa.ezencuestafx.service;
}