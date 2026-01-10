package com.eureka.inheritance.interfaces;

import java.math.BigDecimal;
import java.math.BigInteger;

public class circle implements Shape {
    private BigDecimal radius;
   private circle()
   {}

    public circle(BigDecimal radius) {
        this.radius = radius;
    }

    public BigDecimal getRadius()
    {
        return radius;

    }

    /**
     * calculate the area of a squre
     * this class is forces to override and implelemnt this menthod as it is implementing intrest
     * @return
     */
    public BigDecimal calculateArea()
    {
       return radius.multiply(radius).multiply(new BigDecimal(Math.PI));
    }

}
