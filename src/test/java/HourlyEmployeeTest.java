import EmployeeObjects.HourlyEmployee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class HourlyEmployeeTest {
    HourlyEmployee emp = new HourlyEmployee("Tony", "Stark", 5749, "Service", "Lead Service Manager", 32.85);

    @Test
    void testIncreaseHoursPositive(){
        double hours = 5;
        emp.increaseHours(hours);
        assertEquals(hours, emp.getHoursWorked());
    }
    @Test
    void testIncreaseHoursNegative(){
        double negativeHours = -5;
        emp.increaseHours(negativeHours);
        assertEquals(0, emp.getHoursWorked());
    }
    @Test
    void testAnnualRaise(){
        assertEquals(32.85, emp.getWage());
        emp.annualRaise();
        assertEquals(34.49, emp.getWage());
    }
    @Test
    void testCalculateWeeklyPay35Hours(){
        int hoursWorked = 35;
        emp.increaseHours(hoursWorked);
        assertEquals(1149.75, emp.calculateWeeklyPay());
    }
    @Test
    void testCalculateWeeklyPayOvertime(){
        int hoursWorked = 45;
        emp.increaseHours(hoursWorked);
        assertEquals(1560.38, emp.calculateWeeklyPay());
    }
  
}