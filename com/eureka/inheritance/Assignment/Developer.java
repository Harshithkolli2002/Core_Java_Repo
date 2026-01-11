
package com.eureka.inheritance.Assignment;
import java.math.BigDecimal;

public class Developer extends Employee {
    public Developer(String name, BigDecimal salary, String jobTitle) {
        super(name, salary, jobTitle);
    }
    /**
     * in this method we are creating calculateBonus to calculate Bonus
     * @return Bonus
     */
    @Override
    public BigDecimal calculateBonus() {
        return salary.multiply(new BigDecimal("0.10")); // 10%
    }
    /**
     * in this method we are Creating this method for get the duty of the employee
     * @return JobDuty
     */
    @Override
    public String getJobDuty() {
        return "Build applications";
    }
}
