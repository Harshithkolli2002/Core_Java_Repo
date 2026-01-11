
package com.eureka.inheritance.Assignment;
import java.math.BigDecimal;

public class Manager extends Employee {
    private Employee[] subordinates;
    private int subordinateCount;

    public Manager(String name, BigDecimal salary, String jobTitle, int teamSize) {
        super(name, salary, jobTitle);
        this.subordinates = new Employee[teamSize];
        this.subordinateCount = 0;
    }

    public void addSubordinate(Employee emp) {
        if (subordinateCount < subordinates.length) {
            subordinates[subordinateCount++] = emp;
        } else {
            System.out.println("Team is full for Manager: " + name);
        }
    }
    /**
     * in this method we are creating calculateBonus to calculate Bonus
     * @return Bonus
     */
    @Override
    public BigDecimal calculateBonus() {
        return salary.multiply(new BigDecimal("0.20")); // 20%
    }
    /**
     * in this method we are Creating this method for get the duty of the employee
     * @return JobDuty
     */
    @Override
    public String getJobDuty() {
        return "Manage people and projects";
    }
}
