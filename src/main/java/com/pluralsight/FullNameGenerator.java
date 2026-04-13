package com.pluralsight;

import java.util.Scanner;

public class FullNameGenerator
{
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args)
    {
        start();
    }

    public static void start()
    {
        //String firstName = " ";
        //String middleName = " ";
       //String lastName = " ";
        //String suffixName = " ";

        promptName();

    }

    public static void promptName()
    {
        //String firstName = " ";
        //String middleName = " ";
        //String lastName = " ";
        //String suffixName = " ";

        System.out.println("""
                \\|/          (__)   \s
                     `\\------(oo)
                       ||    (__)
                       ||w--||     \\|/
                   \\|/""");
        System.out.println("Welcome to the full name generator!\n");
        System.out.println("Please enter your first name: \n");

        String firstName = receiveInput();

        System.out.println("Please enter your middle name: \n");

        String middleName = receiveInput();

        System.out.println("Please enter your last name: \n");

        String lastName = receiveInput();

        System.out.println("Please enter your suffix: \n");

        String suffixName = receiveInput();

        arrangeName(firstName, middleName, lastName, suffixName);


    }
    public static String receiveInput()
    {
        String name = input.nextLine();
        return name;
    }

    public static void arrangeName(String fN, String mN, String lN, String sN)
    {
        System.out.printf("Your name is: %s %s %s %s.",fN, mN, lN, sN);
    }

}