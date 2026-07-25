module com.campusbookingsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;

    // JavaFX reflection access
    opens com.campusbookingsystem.main        to javafx.graphics, javafx.fxml;
    opens com.campusbookingsystem.controller   to javafx.fxml;
    opens com.campusbookingsystem.util         to javafx.fxml;
    opens com.campusbookingsystem.model        to javafx.fxml;

    // Phase 2 – model sub-packages opened for JavaFX property binding
    opens com.campusbookingsystem.model.enums    to javafx.fxml;
    opens com.campusbookingsystem.model.user     to javafx.fxml;
    opens com.campusbookingsystem.model.resource to javafx.fxml;
    opens com.campusbookingsystem.model.booking  to javafx.fxml;
    opens com.campusbookingsystem.model.log      to javafx.fxml;

    // Existing exports
    exports com.campusbookingsystem.main;
    exports com.campusbookingsystem.controller;
    exports com.campusbookingsystem.service;
    exports com.campusbookingsystem.repository;
    exports com.campusbookingsystem.model;
    exports com.campusbookingsystem.exception;
    exports com.campusbookingsystem.util;
    exports com.campusbookingsystem.view;

    // Phase 2 – model sub-package exports
    exports com.campusbookingsystem.model.enums;
    exports com.campusbookingsystem.model.user;
    exports com.campusbookingsystem.model.resource;
    exports com.campusbookingsystem.model.booking;
    exports com.campusbookingsystem.model.log;
}
