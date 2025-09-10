import EmployeeObjects.CommissionEmployee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CommisionEmployeeTest {
    CommissionEmployee emp = new CommissionEmployee("Clint", "Barton", 6847, "Sales", "Customer Representative", .0265);

    @Test
    void testIncreaseSales(){
        emp.increaseSales(4);
        emp.increaseSales(-4);
        assertEquals(4, emp.getSales());
    }
    @Test
    void testHolidayBonus(){
        assertEquals(0, emp.holidayBonus());
    }
    @Test
    void testAnnualRaise(){
        emp.annualRaise();
        emp.annualRaise();
        assertEquals(.0305, emp.getRate());
    }
}
