package main;

import gui.guiStadtfuehrung.StadtfuehrungControl;
import gui.guiStadttourismus.StadttourismusControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new StadtfuehrungControl(primaryStage);
		
		Stage fensterStadttourismus = new Stage();
		new StadttourismusControl(fensterStadttourismus);
	}	
	
	public static void main(String[] args){
		launch(args);
		
		//Testfall:Flusstour,12,Gang entlang des Flusses,9,20270109,20270110
	}
}
