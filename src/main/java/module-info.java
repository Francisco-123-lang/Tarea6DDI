module com.vv.tarea6ddi {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.vv.tarea6ddi;
    opens com.vv.tarea6ddi to javafx.fxml;
}