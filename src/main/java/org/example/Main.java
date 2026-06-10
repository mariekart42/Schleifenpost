package org.example;

import org.example.Service.DoingThings;

public class Main {
    public static void main(String[] args) {

        try
        {
            DoingThings things = new DoingThings();
            things.DoTheThing();
        }
        catch (Exception e)
        {
            System.out.println("Exception occurred");
            e.printStackTrace();
        }
    }
}