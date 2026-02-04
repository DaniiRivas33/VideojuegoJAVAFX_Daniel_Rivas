module com.mycompany.javafxvideojuego {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.javafxvideojuego to javafx.fxml;
    exports com.mycompany.javafxvideojuego;
}
