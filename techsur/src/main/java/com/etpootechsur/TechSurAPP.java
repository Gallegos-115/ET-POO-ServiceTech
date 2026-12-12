package com.etpootechsur;

import com.etpootechsur.View.TechSurView;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TechSurAPP extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
       TechSurView view = new TechSurView();
       Scene scene = new Scene(view, 900, 620);

       primaryStage.setTitle("TechSur - Mantención, Reparación y Diagnostico de Dispositivomos Electronicos");
       primaryStage.setScene(scene);
       primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
    
}
