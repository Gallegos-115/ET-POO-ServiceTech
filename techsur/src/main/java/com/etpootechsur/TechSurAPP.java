package com.etpootechsur;


import com.etpootechsur.View.TechSurView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TechSurAPP extends Application {
    
    @Override 
    public void start(Stage primarStage){
        TechSurView view = new TechSurView();
        Scene scene = new Scene(view, 900, 620);

        primarStage.setTitle("TechSur - Mantención, Reparación y Diagnostcio de Dispositivos");
        primarStage.setScene(scene);
        primarStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
