package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import fileCreatorsOumari.ConcreteCreatorCSV;
import fileCreatorsOumari.ConcreteCreatorTXT;
import fileCreatorsOumari.ReaderCreatorOumari;
import fileCreatorsOumari.ReaderProductOumari;
import ownUtil.ObservableVonOumari;
import ownUtil.ObserverVonOumari;

public class StadtfuehrungModel implements ObservableVonOumari{
	 private ArrayList<Stadtfuehrung> stadtfuehrungen = new ArrayList<>();
	 private ReaderCreatorOumari creator;
	 private ReaderProductOumari product;
	 
	 private static StadtfuehrungModel instance;
	 
	 private ArrayList<ObserverVonOumari> observer = new ArrayList<ObserverVonOumari>();

	 

	 public ArrayList<Stadtfuehrung> getStadtfuehrungen() {
		return stadtfuehrungen;
	}

	 public void addStadtfuehrung(Stadtfuehrung stadtfuehrung) {
		 this.stadtfuehrungen.add(stadtfuehrung);
		 this.notifyObserversOumari
		 ();
	 }

	 private StadtfuehrungModel() {
	 }
	 
	 public static StadtfuehrungModel getInstance(){
		 if(instance == null) {
			 instance = new StadtfuehrungModel();
		 }
		 return instance;
		 
	 }	 
	 public void leseAusDatei(String typ) throws IOException{
		 if("csv".equals(typ)) {
			 creator = new ConcreteCreatorCSV();
		 }else {
			 creator = new ConcreteCreatorTXT();
		 }
		 	 
		 
		 product = creator.factoryMethod();
		 
	 
	      			String[] zeile = product.leseAusDatei();
	      			this.stadtfuehrungen.add( new Stadtfuehrung(zeile[0], 
	      				Integer.parseInt(zeile[1]), 
	      				zeile[2], 
	      				Float.parseFloat(zeile[3]), 
	      				zeile[4].split("_")));
	      				product.schliesseDatei();
	      				this.notifyObserversOumari();
	      	  	
	 }
	 
	 public void schreibeStadtfuehrungenInCsvDatei() throws IOException{
			
				BufferedWriter aus 
					= new BufferedWriter(new FileWriter("StadtfuehrungenAusgabe.csv", true));
				//aus.write(stadtfuehrung.gibStadtfuehrungZurueck(';'));
				
				for(Stadtfuehrung stadtfuehrung : this.stadtfuehrungen) {
					aus.write(stadtfuehrung.gibStadtfuehrungZurueck(';'));
				}
				aus.close();
	   		
		}

	 @Override
	 public void addObserverOumari(ObserverVonOumari obs) {
		// TODO Auto-generated method stub
		 observer.add(obs);
		
	 }

	 @Override
	 public void removeObserverOumari(ObserverVonOumari obs) {
		// TODO Auto-generated method stub
		 
		 observer.remove(obs);
		
	 }

	 @Override
	 public void notifyObserversOumari() {
		// TODO Auto-generated method stub
		 for(ObserverVonOumari obs : observer) {
			 obs.update();
		 }
		
	 }

}
