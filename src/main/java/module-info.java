module pe.edu.upeu.demo.calculadorawisho {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;

    opens pe.edu.upeu.demo.calculadorawisho to javafx.fxml;
    exports pe.edu.upeu.demo.calculadorawisho;
}