package com.eureka.inheritance.interfaces;

import java.math.BigDecimal;

public class PlayingWithItaerfcaes {
    public static void main(String args[])
    {
        Square square1 =new Square(new BigDecimal("5"));
        Rectangle rectangle2=new Rectangle(new BigDecimal(7),new BigDecimal(8));
        circle circle1=new circle(new BigDecimal("7"));

        Shape rectangle1=new Rectangle(new BigDecimal("6"),new BigDecimal("7"));
        Shape square2=new Square(new BigDecimal("4"));
        Shape circle2=new circle(new BigDecimal("8"));

        Shape[] shapeArray=new Shape[]{square1,rectangle1};
        calculateTotalArea(shapeArray);
        System.out.println(circle1.calculateArea());
    }
 private static void calculateTotalArea(Shape[] shapeArray)
    {
        BigDecimal totalArea=BigDecimal.ZERO;
        for(Shape eachShape:shapeArray)
        {
            totalArea=totalArea.add(eachShape.calculateArea());

        }
        System.out.println("Total Area of all shapes "+totalArea);
    }

}
