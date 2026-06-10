package org.example.Service;

import org.example.Exception.ContinueableException;
import org.example.Repository.CustomerRepository;
import java.sql.SQLException;
import java.util.Scanner;

public class DoingThings {

    private final Scanner _sc = new Scanner(System.in);
    private final CustomerRepository _customerRepo = new CustomerRepository();
    private final String LOOP_TEXT = "\n=== Customer Management ===\n1. Show customer\n2. Search customer\n3. Exit\nPls choose: ";


    public void DoTheThing() throws SQLException {
        while (true)
        {
            try
            {
                System.out.print(LOOP_TEXT);
                switch (_sc.nextInt())
                {
                    case 1: // Show customer
                        System.out.println(_customerRepo.findAll());
                        break;
                    case 2: // Search customer
                        _sc.nextLine();
                        System.out.print("Who are you searching for: ");
                        System.out.println(_customerRepo.find(validateName(_sc.nextLine())));
                        break;
                    case 3: // exit
                        System.out.println("Byeeee");
                        break;
                    default:
                        System.out.println("Invalid Input. Try again.");
                }

            } catch (Exception e) {
                if (!(e instanceof ContinueableException))
                    throw e;
                System.out.println("Sorry, can't do what you ask for because: " + e.getMessage());
            }
        }
    }


    // only returns name if it's in the right shape
    // 'name name'
    // invalid eg. 'name', '', 'name name name'
    private String[] validateName(String name) {
        if (name != null)
        {
            name = name.trim();
            String[] parts = name.split(" ");

            if (parts.length == 2 && !parts[0].isEmpty() && !parts[1].isEmpty())
                return parts;
        }
        throw new ContinueableException("The provided name was in the wrong format: '" + name + "'");
    }
}
