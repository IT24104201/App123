module com.moviebooking.student {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.sql;

    opens student to javafx.fxml;
    exports student;
}