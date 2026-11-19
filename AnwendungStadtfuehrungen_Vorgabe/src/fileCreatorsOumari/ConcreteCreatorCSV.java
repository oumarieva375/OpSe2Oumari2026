package fileCreatorsOumari;

import java.io.IOException;

public class ConcreteCreatorCSV extends ReaderCreatorOumari{

	@Override
	public ReaderProductOumari factoryMethod() throws IOException {
		// TODO Auto-generated method stub
		return new ConcreteProductCSV();
	}
	
	

}
