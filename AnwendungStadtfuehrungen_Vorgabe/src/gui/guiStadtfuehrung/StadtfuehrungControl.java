package gui.guiStadtfuehrung;

import java.io.IOException;
import business.Stadtfuehrung;
import business.StadtfuehrungModel;
import javafx.stage.Stage;
import ownUtil.ObserverVonOumari;

public class StadtfuehrungControl implements ObserverVonOumari{
	private StadtfuehrungView view;
	private StadtfuehrungModel model;
	
	public StadtfuehrungControl(Stage primaryStage) {
	
		this.model = StadtfuehrungModel.getInstance();
		this.view =  new StadtfuehrungView(this, this.model, primaryStage);
		
		this.model.addObserverOumari(this);
	}
	
	public void nehmeStadtfuehrungAuf(String titel, String identnummer, String kurzbeschreibung, String startuhrzeit, String daten){
    	try{ 
    		Stadtfuehrung s = new Stadtfuehrung(
    			titel, 
   	        Integer.parseInt(identnummer),
   	        kurzbeschreibung,
   	        Float.parseFloat(startuhrzeit),
    		    daten.split(";"));
    		model.setStadtfuehrung(s);
    		//view.zeigeInformationsfensterAn("Die Stadtfuehrung wurde aufgenommen!");
       	}
       	catch(Exception exc){
       		view.zeigeFehlermeldungsfensterAn(exc.getMessage());
     	}
    }
   
        	  
    public void leseAusDatei(String typ){
    	try {
      	
      		model.leseAusDatei(typ);
      	  		//view.zeigeInformationsfensterAn(
      	  	   	//	"Das Stadtfuehrung wurde gelesen!");
      		
       		
		}
		catch(IOException exc){
			//exc.printStackTrace();
			view.zeigeFehlermeldungsfensterAn(
				"IOException beim Lesen!");
		}
		catch(Exception exc){
			//exc.printStackTrace();
			view.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Lesen!");
		}
	}
		
	public void schreibeStadtfuehrungenInCsvDatei() {
		try {
			model.schreibeStadtfuehrungenInCsvDatei();
   			view.zeigeInformationsfensterAn(
	   			"Die Stadtfuehrungen wurden gespeichert!");
		}	
		catch(IOException exc){
			view.zeigeFehlermeldungsfensterAn(
				"IOException beim Speichern!");
		}
		catch(Exception exc){
			view.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Speichern!");
		}
	}

	@Override
	public void update() {
		view.zeigeStadtfuehrungenAn();
		
	}

}
