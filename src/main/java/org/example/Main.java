package org.example;

import org.example.Config.DbConnector;
import org.example.Entity.Customer;
import org.example.Repository.CustomerRepository;

import java.sql.*;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CustomerRepository customerRepository = new CustomerRepository();
        boolean running = true;
        while (running)
        {
            System.out.println("\n=== Customers ===");
            System.out.println("1. Show Customer");
            System.out.println("2. Find Customer");
            System.out.println("3. Exit");
            System.out.print("Pls choose: ");

            switch (GetUserChoice())
            {
                case 1:
                    System.out.println(customerRepository.findAll());
                    break;
                case 2:

                    break;
                case 3:
                    running = ExitProgram();
                    break;
                default:
                    System.out.println("Invalid Input. Try again.");
            }
        }
    }



//    private static String GetUserChoice(Class<Integer> integerClass) {
//        Scanner sc = new Scanner(System.in);
//        return sc.nextLine();
//    }

    private static int GetUserChoice() {
        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }


    private static void FindCustomer() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Name of customer: ");
        String name = scanner.nextLine();

        try (Connection conn = DbConnector.getConnection())
        {

            PreparedStatement pstmt = conn.prepareStatement(
                    "SELECT p_kunden_id, vorname, nachname FROM t_kunden WHERE vorname LIKE ? OR nachname LIKE ? ORDER BY nachname, vorname");

            String suchmuster = "%" + name + "%";
            pstmt.setString(1, suchmuster);
            pstmt.setString(2, suchmuster);

            ResultSet rs = pstmt.executeQuery();

            System.out.printf("%-10s %-20s %-20s\n", "ID", "Vorname", "Nachname");
            System.out.println("--------------------------------------------------------");

            while (rs.next()) {
                int id = rs.getInt("p_kunden_id");
                String vorname = rs.getString("vorname");
                String nachname = rs.getString("nachname");
                System.out.printf("%-10d %-20s %-20s\n", id, vorname, nachname);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean ExitProgram()
    {
        System.out.println("Exit program");
        return false;
    }



}