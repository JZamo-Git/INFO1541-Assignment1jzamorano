package EmployeeObjects;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class TestingAnnotations {

    public static void main(String[] args){
        CommissionEmployee comEmp = new CommissionEmployee("Clint", "Barton", 6847, "Sales", "Customer Representative", .0265);
        SalaryEmployee salEmp = new SalaryEmployee("Steve", "Rodgers", 3781, "Sales", "Manager", 64325);
        HourlyEmployee hourEmp = new HourlyEmployee("Tony", "Stark", 5749, "Service", "Lead Service Manager", 32.85);

        int employeeTypes = 0;
        if(comEmp.getClass().isAnnotationPresent(EmployeesType.class)){
            employeeTypes ++;
        }
        if(salEmp.getClass().isAnnotationPresent(EmployeesType.class)){
            employeeTypes ++;
        }
        if(hourEmp.getClass().isAnnotationPresent(EmployeesType.class)){
            employeeTypes ++;
        }
        System.out.println("You have " + employeeTypes + " employee types");
        //getting the payrate for commission types using annotations
        for(Field field : comEmp.getClass().getDeclaredFields()){
            if(field.isAnnotationPresent(PayRate.class)){
                field.setAccessible(true);
                //The field.get method throws a checked exception that we must handle in order to compile
                try{
                    System.out.println("Commission Pay Rate: " + field.get(comEmp) + " percent");
                }
                catch(IllegalAccessException e){
                    System.out.println("illegal access exception");
                }

            }
        }
        //getting the weekly pay for commissioni types using annotations
        // note: without inputted hours/sales, the weekly pay will be 0
        for(Method method :comEmp.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(WeeklyPayCalculator.class)) {
                method.setAccessible(true);
                try {
                    System.out.println("Weekly pay: " + method.invoke(comEmp));
                } catch (IllegalAccessException | InvocationTargetException e) {
                    System.out.println("the invoke method threw a checked exception");

                }


            }
        }
        //getting the payrate for salary types using annotations
        for(Field field : salEmp.getClass().getDeclaredFields()){
            if(field.isAnnotationPresent(PayRate.class)){
                field.setAccessible(true);
                try{
                    System.out.println("Salary is: $" + field.get(salEmp));
                }
                catch(IllegalAccessException e){
                    System.out.println("illegal access exception");
                }
            }
        }
        //getting the weekly pay for salary employee using annotations
        for(Method method : salEmp.getClass().getDeclaredMethods()){
            if(method.isAnnotationPresent(WeeklyPayCalculator.class)){
                method.setAccessible(true);
                try{
                    System.out.println("Weekly pay is: $" + method.invoke(salEmp));
                }
                catch(IllegalAccessException | InvocationTargetException e){
                    System.out.println("the invoke method threw a checked exception");
                }
            }
        }
        //getting the hourly pay rate using annotations
        for(Field field : hourEmp.getClass().getDeclaredFields()){
            if(field.isAnnotationPresent(PayRate.class)){
                field.setAccessible(true);
                try{
                    System.out.println("Hourly pay rate is $" + field.get(hourEmp));
                }
                catch(IllegalAccessException e){
                    System.out.println("illegal access exception");
                }
            }
        }
        //getting the weekly pay for hourly using annotations
        //note: pay will be zero because no hours have been inputted
        for(Method method : hourEmp.getClass().getDeclaredMethods()){
            if(method.isAnnotationPresent(WeeklyPayCalculator.class)){
                method.setAccessible(true);
                try{
                    System.out.println("Weekly pay is: $" + method.invoke(hourEmp));
                }
                catch(IllegalAccessException | InvocationTargetException e){
                    System.out.println("the invoke method threw a checked exception");
                }
            }
        }
    }

}
