package com.pluralsight.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Person> personList = new ArrayList<>();

        Person person1 = new Person("Ray1", "Mon1", 25);
        Person person2 = new Person("Ray2", "Mon2", 26);
        Person person3 = new Person("Ray3", "Mon3", 29);
        Person person4 = new Person("Ray4", "Mon4", 28);
        Person person5 = new Person("Ray5", "Mon5", 30);
        Person person6 = new Person("Ray6", "Mon6", 30);
        Person person7 = new Person("Ray7", "Mon7", 32);
        Person person8 = new Person("Ray8", "Mon8", 35);
        Person person9 = new Person("Ray9", "Mon9", 34);
        Person person10 = new Person("Ray10", "Mon10", 15);

        personList.add(person1);
        personList.add(person2);
        personList.add(person3);
        personList.add(person4);
        personList.add(person5);
        personList.add(person6);
        personList.add(person7);
        personList.add(person8);
        personList.add(person9);
        personList.add(person10);

        for (Person p: personList){
            System.out.println(p);
        }

        System.out.println("Enter the first name or last name: ");
        String name = scanner.nextLine();

        for (Person p: personList){
            if(name.equalsIgnoreCase(p.getFirstName()) || name.equalsIgnoreCase(p.getLastName())){
                System.out.println(p);
            }
        }


        double totalAge = 0;
        double averageAge = 0;

        for (Person p: personList) {
            totalAge += p.getAge();
        }
        averageAge = totalAge/ personList.size();
        System.out.println(averageAge);

        int old = Integer.MIN_VALUE;
        for (Person p: personList) {
            if (p.getAge() > old) {
                old = p.getAge();
            }
        }
        System.out.println(old);

        int young = Integer.MAX_VALUE;
        for (Person p: personList) {
            if (p.getAge() < young) {
                young = p.getAge();
            }
        }
        System.out.println(young);


    }



}
