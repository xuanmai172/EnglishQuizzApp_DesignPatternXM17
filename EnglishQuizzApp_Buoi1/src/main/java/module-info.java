module com.ntxm.englishquizzapp_buoi1 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.ntxm.englishquizzapp_buoi1 to javafx.fxml;
    exports com.ntxm.englishquizzapp_buoi1;
}
