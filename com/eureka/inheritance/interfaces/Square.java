package com.eureka.inheritance.interfaces;

import java.math.BigDecimal;

public class Square implements Shape {

    private BigDecimal side;

    private Square() {
    }

    public Square(BigDecimal side) {
        this.side = side;
    }

    public BigDecimal getSide()
    {
        return side;

    }

    /**
     * calculate the area of a squre
     * this class is forces to override and implelemnt this menthod as it is implementing intrest
     * @return
     */
    public BigDecimal calculateArea()
    {
        return side.multiply(side);
    }





}
