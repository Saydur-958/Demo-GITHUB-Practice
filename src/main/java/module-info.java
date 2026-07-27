module com.example.demogithubpractice {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.demogithubpractice to javafx.fxml;
    exports com.example.demogithubpractice;
}