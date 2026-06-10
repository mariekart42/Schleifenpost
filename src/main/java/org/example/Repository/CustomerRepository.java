package org.example.Repository;

import org.example.Config.DbConnector;
import org.example.Entity.Customer;
import org.example.Exception.ContinueableException;
import org.example.Util.CustomerColumns;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepository {

    public List<Customer> findAll() throws SQLException {
        String sql = """
                    SELECT *
                    FROM %s
                    ORDER BY %s ASC, %s ASC
                """.formatted(
                    CustomerColumns.TABLE,
                    CustomerColumns.FIRST_NAME,
                    CustomerColumns.LAST_NAME
        );
        return mapRows(query(sql));
    }



    public Customer find(String[] customerName) throws SQLException {

        try
        {
            String sql = """
                    SELECT *
                    FROM %s
                    WHERE %s LIKE '%s' AND %s LIKE '%s'
                    ORDER BY %s, %s
                    """.formatted(CustomerColumns.TABLE,
                        CustomerColumns.FIRST_NAME,
                        customerName[0],
                        CustomerColumns.LAST_NAME,
                        customerName[1],
                        CustomerColumns.FIRST_NAME,
                        CustomerColumns.LAST_NAME
            );
            return mapRow(query(sql));
        } catch (Exception e) {
            if (e instanceof ContinueableException)
                throw new ContinueableException("No customer found with that name");
            throw e;
        }
    }


    private ResultSet query(String sql) throws SQLException {
        return DbConnector.getConnection().prepareStatement(sql).executeQuery();
    }


    private List<Customer> mapRows(ResultSet rs) throws SQLException {
        List<Customer> customers = new ArrayList<>();

        while (rs.next())
            customers.add(mapRow(rs));

        return customers;
    }


    private Customer mapRow(ResultSet rs) throws SQLException {

        if (rs.next())
            return new Customer(
                rs.getInt(CustomerColumns.ID),
                rs.getString(CustomerColumns.FIRST_NAME),
                rs.getString(CustomerColumns.LAST_NAME),
                rs.getString(CustomerColumns.STREET),
                rs.getInt(CustomerColumns.HOUSE_NR),
                rs.getString(CustomerColumns.ADDRESS_ADDITION),
                rs.getString(CustomerColumns.POSTAL_CODE),
                rs.getString(CustomerColumns.CITY),
                rs.getString(CustomerColumns.COUNTRY),
                rs.getString(CustomerColumns.EMAIL),
                rs.getTimestamp(CustomerColumns.REGISTERED_SINCE),
                rs.getBoolean(CustomerColumns.NEWSLETTER_SUBSCRIPTION)
            );
        else
            throw new ContinueableException("");
    }
}
