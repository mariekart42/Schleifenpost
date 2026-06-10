package org.example.Repository;

import org.example.Config.DbConnector;
import org.example.Entity.Customer;
import org.example.Util.CustomerColumns;

import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepository {

    public List<Customer> findAll()
    {
        String sql = """
                    SELECT *
                    FROM %s
                    ORDER BY %s ASC, %s ASC
                """.formatted(
                    CustomerColumns.TABLE,
                    CustomerColumns.FIRST_NAME,
                    CustomerColumns.LAST_NAME
        );

        try (Connection conn = DbConnector.getConnection())
        {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            if (rs.next())
                return mapRow(rs);
            return new ArrayList<>(0);

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Unable to retrieve all customer");
        }
    }

    private List<Customer> mapRow(ResultSet rs) throws SQLException {
        List<Customer> customers = new ArrayList<>();
        while (rs.next())
        {
            customers.add(new Customer(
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
            ));
        }
        return customers;
    }
}
