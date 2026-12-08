module com.example.pizzerialili {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;


    opens com.example.pizzerialili to javafx.fxml;
    opens com.example.pizzerialili.entity to javafx.base;
    exports com.example.pizzerialili;
}
