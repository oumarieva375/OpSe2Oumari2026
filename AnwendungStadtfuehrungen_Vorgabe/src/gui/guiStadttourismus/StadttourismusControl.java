package gui.guiStadttourismus;

import business.StadtfuehrungModel;
import javafx.stage.Stage;
import ownUtil.ObserverVonOumari;

public class StadttourismusControl implements ObserverVonOumari{
	private StadttourismusView stadttourismusView;
	
	private StadtfuehrungModel stadtfuehrungModel;
	
	public StadttourismusControl(Stage primaryStage) {
		this.stadtfuehrungModel =  StadtfuehrungModel.getInstance();
		
		this.stadttourismusView = new StadttourismusView(this, primaryStage, stadtfuehrungModel);
		
		this.stadtfuehrungModel.addObserverOumari(this);
		
		
	}

	@Override
	public void update() {
		
		stadttourismusView.zeigeStadtfuehrungenAn();
	}

}
