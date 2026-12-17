package business;

import static org.junit.jupiter.api.Assertions.*;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;

class StadtfuehrungTest {

	@Test
	void test() {
		//il("Not yet implemented");
		
		Stadtfuehrung s = new Stadtfuehrung("Flusstour",12,"Gang entlang des Flusses",9,new String[] {"20270109,20270110"});
		
		BooleanSupplier bs = ()-> s.getIdentnummer() == 12;
		
		assertTrue(bs);
	}
	
	@Test
	void test2() {
		//il("Not yet implemented");
		
		Throwable exc = assertThrows(IllegalArgumentException.class, () -> new Stadtfuehrung("Flusstour",12,"Gang entlang des Flusses",9, null));
		
		//BooleanSupplier bs = ()-> s.getIdentnummer() == 12;
		
		//assertTrue(bs);
	}

}
