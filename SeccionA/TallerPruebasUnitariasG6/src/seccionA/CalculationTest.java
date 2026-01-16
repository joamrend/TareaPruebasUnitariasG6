package seccionA;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CalculationTest {
	@Test
	public void testFindMax() {
		assertEquals(4,Calculation.findMax(new int[] {1,3,4,2}));
		assertEquals(-1,Calculation.findMax(new int[] {-12,-1,-3,-4,-2}));
		assertEquals(15,Calculation.findMax(new int[] {-10,5,0,15}));
		assertEquals(2,Calculation.findMax(new int[] {2,-1,-2,-15,0}));
		assertEquals(12,Calculation.findMax(new int[] {-7,12,12,-3}));
	}
}
