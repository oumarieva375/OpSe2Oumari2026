package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import fileCreatorsOumari.ConcreteCreatorCSV;
import fileCreatorsOumari.ConcreteCreatorTXT;
import fileCreatorsOumari.ReaderCreatorOumari;
import fileCreatorsOumari.ReaderProductOumari;

public class StadtfuehrungModel {
	 private Stadtfuehrung stadtfuehrung;
	 private ReaderCreatorOumari creator;
	 private ReaderProductOumari product;

	 public Stadtfuehrung getStadtfuehrung() {
		 return stadtfuehrung;
	 }

	 public void setStadtfuehrung(Stadtfuehrung stadtfuehrung) {
		 this.stadtfuehrung = stadtfuehrung;
	 }

	 public StadtfuehrungModel() {
	 }
	 
	 public void leseAusDatei(String typ) throws IOException{
		 if("csv".equals(typ)) {
			 creator = new ConcreteCreatorCSV();
		 }else {
			 creator = new ConcreteCreatorTXT();
		 }
		 	 
		 
		 product = creator.factoryMethod();
		 
	 
	      			String[] zeile = product.leseAusDatei();
	      			this.stadtfuehrung = new Stadtfuehrung(zeile[0], 
	      				Integer.parseInt(zeile[1]), 
	      				zeile[2], 
	      				Float.parseFloat(zeile[3]), 
	      				zeile[4].split("_"));
	      				product.schliesseDatei();
	      	  	
	 }
	 
	 public void schreibeStadtfuehrungenInCsvDatei() throws IOException{
			
				BufferedWriter aus 
					= new BufferedWriter(new FileWriter("StadtfuehrungenAusgabe.csv", true));
				aus.write(stadtfuehrung.gibStadtfuehrungZurueck(';'));
				aus.close();
	   		
		}

}
