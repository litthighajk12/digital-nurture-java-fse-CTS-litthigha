import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class StudentDAO {

    private static final String URL =
            "jdbc:mysql://localhost:3306/studentdb";

    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    public void insertStudent(int id, String name) {

        try {

            Connection connection =
                    DriverManager.getConnection(URL, USERNAME, PASSWORD);

            String query =
                    "INSERT INTO students(id,name) VALUES(?,?)";

            PreparedStatement statement =
                    connection.prepareStatement(query);

            statement.setInt(1, id);
            statement.setString(2, name);

            statement.executeUpdate();

            connection.close();

            System.out.println("Student inserted successfully");
        }

        catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    public void updateStudent(int id, String name) {

        try {

            Connection connection =
                    DriverManager.getConnection(URL, USERNAME, PASSWORD);

            String query =
                    "UPDATE students SET name=? WHERE id=?";

            PreparedStatement statement =
                    connection.prepareStatement(query);

            statement.setString(1, name);
            statement.setInt(2, id);

            statement.executeUpdate();

            connection.close();

            System.out.println("Student updated successfully");
        }

        catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        dao.insertStudent(101, "Arun");
        dao.updateStudent(101, "Karthik");
    }
}