package com.eureka.inheritance.interfaces;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class ShapesListPlayGround {
    public static void main(String[] args) {
        List<Rectangle> rectangleArrayList = new ArrayList<>();
        Rectangle rectangle1 = new Rectangle(new BigDecimal(4), new BigDecimal(5));
        Rectangle rectangle2 = new Rectangle(new BigDecimal(6), new BigDecimal(9));
        rectangleArrayList.add(rectangle1);
        rectangleArrayList.add(rectangle2);
        List<circle> circleList = new ArrayList<>();
        circle circle1 = new circle(new BigDecimal(5));
        circleList.add(circle1);
        List<Square> squareList = new ArrayList<>();
        Square square1 = new Square(new BigDecimal(4));
        squareList.add(square1);
        List<Shape> shapeList=new ArrayList<>();
        shapeList.add(rectangle1);
        shapeList.add(rectangle2);
        shapeList.add(circle1);
        shapeList.add(square1);
        calculatearea(rectangleArrayList);
        calculatearea(shapeList);
        calculatearea(squareList);
        calculatearea(circleList);
    }
    public static void calculatearea(List<? extends Shape> ShapeList)
    { BigDecimal Totalarea= new BigDecimal("0");
        for (Shape eacharea : ShapeList) {
             Totalarea=Totalarea.add(eacharea.calculateArea());
        }
        System.out.println("The are of given shape are"+Totalarea);

    }
}
