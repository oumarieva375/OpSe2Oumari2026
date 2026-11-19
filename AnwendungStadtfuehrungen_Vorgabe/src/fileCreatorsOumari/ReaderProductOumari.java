package fileCreatorsOumari;

import java.io.IOException;

public abstract class ReaderProductOumari {
	
	public abstract String[] leseAusDatei() throws IOException;
	
	public abstract void schliesseDatei() throws IOException;

}
