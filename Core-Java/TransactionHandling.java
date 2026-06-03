import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class TransactionHandling {

    public static void transfer(int fromId,
                                int toId,
                                double amount) {

        String url =
                "jdbc:mysql://localhost:3306/bankdb";

        String username = "root";
        String password = "root";

        try {

            Connection connection =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );

            connection.setAutoCommit(false);

            PreparedStatement debit =
                    connection.prepareStatement(
                            "UPDATE accounts SET balance = balance - ? WHERE id = ?"
                    );

            debit.setDouble(1, amount);
            debit.setInt(2, fromId);
            debit.executeUpdate();

            PreparedStatement credit =
                    connection.prepareStatement(
                            "UPDATE accounts SET balance = balance + ? WHERE id = ?"
                    );

            credit.setDouble(1, amount);
            credit.setInt(2, toId);
            credit.executeUpdate();

            connection.commit();

            System.out.println("Transaction Successful");

            connection.close();
        }

        catch (Exception e) {

            System.out.println("Transaction Failed");
        }
    }

    public static void main(String[] args) {

        transfer(1, 2, 1000);
    }
}