package fileCreatorsOumari;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteProductCSV extends ReaderProductOumari{
	
	private BufferedReader reader;

	public ConcreteProductCSV() throws IOException{
		reader = new BufferedReader(new FileReader("Stadtfuehrung.csv"));
	}

	@Override
	public String[] leseAusDatei() throws IOException {
		String[] zeile = reader.readLine().split(";");
		return zeile;
	}

	@Override
	public void schliesseDatei() throws IOException {
		reader.close();
		
	}
	
	

}
