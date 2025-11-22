module com.gunesezgikus.quizsystem {
    requires javafx.controls;
    requires com.fasterxml.jackson.databind;

    exports quiz;
    exports quiz.gui;

    opens quiz to com.fasterxml.jackson.databind;
    opens quiz.gui to javafx.graphics;
}
