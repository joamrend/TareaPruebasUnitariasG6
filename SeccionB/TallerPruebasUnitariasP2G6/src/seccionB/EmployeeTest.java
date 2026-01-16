package seccionB;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Assume;
import java.time.LocalDate;

public class EmployeeTest {
	@Test
	public void testWorkerUSDPar() {
		// Escenario 1: Worker, 1000 USD, 0% bono
		Employee emp = new Employee(1000, "USD", 0, EmployeeType.Worker);
		
		// Assumption: Solo corre este test si estamos en un mes PAR
		int month = LocalDate.now().getMonthValue();
		Assume.assumeTrue(month % 2 == 0);
		
		// El resultado esperado es 1000.0
		assertEquals(1000.0f, emp.cs(), 0.01);
	}
	
	private final int currentMonth = LocalDate.now().getMonthValue();
	
	@Test
	public void testCase2_ManagerUSDPar() {
		// Validar salario de Manager: $1000 + (200 * 0.7)
		Assume.assumeTrue(currentMonth % 2 == 0);
		Employee emp = new Employee(1000, "USD", 200, EmployeeType.Manager);
		assertEquals(1140.0f, emp.cs(), 0.01);
	}
	
	@Test
	public void testCase3_SupervisorUSDPar() {
		// Validar salario de Supervisor: $1000 + (200 * 0.35)
		Assume.assumeTrue(currentMonth % 2 == 0);
		Employee emp = new Employee(1000, "USD", 200, EmployeeType.Supervisor);
		assertEquals(1070.0f, emp.cs(), 0.01);
	}
	
	@Test
	public void testCase4_WorkerEURPar() {
		// Verificar descuento del 5% por moneda distinto a USD.
		Assume.assumeTrue(currentMonth % 2 == 0);
		Employee emp = new Employee(1000, "EUR", 0, EmployeeType.Worker);
		assertEquals(950.0f, emp.cs(), 0.01);
	}
	
	@Test
	public void testCase5_ManagerEURImpar() {
		// Validar descuento moneda + bono Manager + décimo
		Assume.assumeTrue(currentMonth % 2 != 0);
		Employee emp = new Employee(1000, "EUR", 200, EmployeeType.Manager);
		assertEquals(1154.33f, emp.cs(), 0.01);
	}
	
	@Test(expected = NullPointerException.class)
	public void testCase6_TypeNotDefined() {
		// Probar el comportamiento con un tipo no definido de Employee
		Employee emp = new Employee(1000, "USD", 0, null);
		emp.cs();
	}
	
	private final float RMU = 386.0f;
	
	@Test
	public void testCase7_WorkerBonus() {
		// Worker recibe exactamente el RMU como bono
		Employee emp = new Employee(1000, "USD", 0, EmployeeType.Worker);
		assertEquals(RMU, emp.CalculateYearBonus(), 0.01);
	}
	
	@Test
	public void testCase8_ManagerBonus() {
		// Manager recibe salario + 100% del RMU
		Employee emp = new Employee(1000, "USD", 0, EmployeeType.Manager);
		assertEquals(1386.0f, emp.CalculateYearBonus(), 0.01);
	}
	
	@Test
	public void testCase9_SupervisorBonus() {
		// Supervisor recibe salario + 50% del RMU
		Employee emp = new Employee(1000, "USD", 0, EmployeeType.Supervisor);
		assertEquals(1193.0f, emp.CalculateYearBonus(), 0.01);
	}
	
	@Test
	public void testCase10_WorkerEURBonus() {
		// Validar que para Worker el bono es RMU fijo, sin importar la moneda
		Employee emp = new Employee(1000, "EUR", 0, EmployeeType.Worker);
		assertEquals(RMU, emp.CalculateYearBonus(), 0.01);
	}
}
