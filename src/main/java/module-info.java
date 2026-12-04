module com.example.postsurgeryrecoverylog {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.xerial.sqlitejdbc;

    opens com.example.postsurgeryrecoverylog to javafx.fxml;
    exports com.example.postsurgeryrecoverylog;
    exports com.example.postsurgeryrecoverylog.recovery;
    opens com.example.postsurgeryrecoverylog.recovery to javafx.fxml;
    exports com.example.postsurgeryrecoverylog.database;
    opens com.example.postsurgeryrecoverylog.database to javafx.fxml;
}