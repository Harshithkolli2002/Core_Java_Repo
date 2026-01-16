package com.eureka;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//"Write a Java program that uses List to store Person(id, name and age) objects
//Allow the user to input id, name and age.
//Support searching for a person by id and  display the name and age."
public class PersonDetails {
    String name;
    int age;
    int id;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        List<PersonDetails> personList=new ArrayList<>();
        System.out.println("PLease enter no pepole details you want to enter");
        int personsCount=sc.nextInt();
        for (int i = 0; i < personsCount; i++) {
            personList.add(new PersonDetails());
        }

        int count = 1;
        for (PersonDetails personDetails : personList) {
            System.out.println("Please enter your name of person"+count);
            personDetails.setName(sc.next());
            System.out.println("Please enter your id of person"+count);
            personDetails.setId(sc.nextInt());
            System.out.println("Please enter your age of person"+count);
            personDetails.setAge(sc.nextInt());
            System.out.println("------------------------");
            count++;
        }
        count = 1;
        for (PersonDetails personDetails : personList) {
            System.out.println("\nPerson"+count);
            System.out.println("Name: "+personDetails.getName());
            System.out.println("Age: "+personDetails.getAge());
            System.out.println("ID: "+personDetails.getId());
            System.out.println("============================");
            count++;
        }
        System.out.println("Please enter the id your looking for");
        int getId=sc.nextInt();
        System.out.println(personListContains(personList,getId));

    }
    public static  boolean personListContains(List<PersonDetails> list, int idToFind) {
        for (PersonDetails p : list) {
            if (p.getId() == idToFind) {
                return true;
            }
        }
        return false;
    }

}
