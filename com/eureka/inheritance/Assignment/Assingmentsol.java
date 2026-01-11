package com.eureka.inheritance.Assignment;
import java.math.BigDecimal;

public class Assingmentsol {
    public static void main(String[] args) {
        // 1. Assigning roles by creating specific objects
        Manager m = new Manager("Harry", new BigDecimal("100000"), "Manager", 5);
        Developer d = new Developer("Sinjith", new BigDecimal("80000"), "Developer");
        Tester t = new Tester("Arvind", new BigDecimal("50000"), "Tester");

        // 2. Manager manages subordinates
        m.addSubordinate(d);
        m.addSubordinate(t);

        // 3. Put everyone in an array to process the Total Bonus
        Employee[] company = {m, d, t};

        BigDecimal totalBonus = BigDecimal.ZERO;

        System.out.println("--- Employee Records ---");
        for (Employee e : company) {
            e.displayInfo();
            System.out.println("Duty: " + e.getJobDuty());

            BigDecimal bonus = e.calculateBonus();
            System.out.println("Bonus: $" + bonus);
            System.out.println("-------------------------");

            totalBonus = totalBonus.add(bonus);
        }

        System.out.println("Total Bonus Handed Out: $" + totalBonus);
    }
}