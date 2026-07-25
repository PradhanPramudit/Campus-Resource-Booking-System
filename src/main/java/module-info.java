module com.campusbookingsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;

    opens com.campusbookingsystem.main       to javafx.graphics, javafx.fxml;
    opens com.campusbookingsystem.controller  to javafx.fxml;
    opens com.campusbookingsystem.util        to javafx.fxml;
    opens com.campusbookingsystem.model       to javafx.fxml;

    exports com.campusbookingsystem.main;
    exports com.campusbookingsystem.controller;
    exports com.campusbookingsystem.service;
    exports com.campusbookingsystem.repository;
    exports com.campusbookingsystem.model;
    exports com.campusbookingsystem.exception;
    exports com.campusbookingsystem.util;
    exports com.campusbookingsystem.view;
}
