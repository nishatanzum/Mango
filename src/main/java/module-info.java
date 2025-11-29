module iub.oop.courseproject.mango {
    requires javafx.controls;
    requires javafx.fxml;


    opens iub.oop.courseproject.mango to javafx.fxml;
    exports iub.oop.courseproject.mango;
}