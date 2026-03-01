package org.example;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {


    public static void main(String[] args) {

        System.out.println("Task one :");

        Stream<String> names = Stream.of("aBc", "d", "ef");


           names.map(String::toUpperCase)
                .forEach(System.out::println);

        second s=new second();
         s.NonEmptyStrings();
         three n=new three();
         n.StudentA();
         four d=new four();
         d.dates();
    }
}

 class second {

    void NonEmptyStrings(){

        System.out.println("Task two : ");
        List<String> strings = Arrays.asList("abc", "abc","", "bc", "efg", "abcd", "", "jkl");

        List<String> nonEmptyStrings = strings.stream()
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());

        System.out.println(nonEmptyStrings);
    }
}

class three{
    void StudentA(){

        System.out.println("Task Tree : ");
        List<String> name=Arrays.asList("Arun","Siva","RAM","Dhamodharan","Rajesh",
                "sithesh","Suresh","jayakumar","Muthu","Hema","arun");

        List<String>findnames=name.stream()
                .filter(Objects::nonNull)
                .filter(s->s.startsWith("A"))
                .collect(Collectors.toList());

        System.out.println(findnames);

    }

}

class four{
    void dates(){

        System.out.println("Task Four : ");

        Scanner tex=new Scanner(System.in);
        System.out.println("Enter the data birth: dd-mm-yyyy");
        String input=tex.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate birthdate=null;
        try {
            birthdate=LocalDate.parse(input,formatter);
        }catch (Exception e){
            System.out.println("Invalid date formate , pls enter valid formate");
        }

        LocalDate current=LocalDate.now();

        Period age =Period.between(birthdate,current);

        System.out.println("age : "+ age.getYears()+"  _ "+"Month : "+age.getMonths()+" _ "+"dates :" +age.getDays());


    }
}