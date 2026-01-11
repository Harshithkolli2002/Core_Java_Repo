

package com.eureka.inheritance.Assignment;
import java.math.BigDecimal;

public abstract class Employee {
    protected String name;
    protected BigDecimal salary;
    protected String jobTitle;

    public Employee(String name, BigDecimal salary, String jobTitle) {
        this.name = name;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    // Every employee must implement these specifically
    public abstract BigDecimal calculateBonus();
    public abstract String getJobDuty();

    /**
     * Printing name and role and salary
     */
    public void displayInfo() {
        System.out.println("Name: " + name + " | Role: " + jobTitle + " | Salary: $" + salary);
    }
}
