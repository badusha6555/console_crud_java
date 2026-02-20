import oracle.jdbc.proxy.annotation.Pre;

import java.sql.*;
import java.util.Scanner;

public class JdbcExample {

    static final String URL = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
    static final String USER = "jdbcuser";
    static final String PASSWORD = "jdbc123";

    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n======USER CRUD MENU=====");
            System.out.println("1. Create User");
            System.out.println("2. Update User");
            System.out.println("3. Delete User");
            System.out.println("4. Show All Users");
            System.out.println("5. Exit");
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    addUser(sc);
                    break;
                    case 2:
                        updateUser(sc);
                        break;
                        case 3:
                            deleteUser(sc);
                            break;
                            case 4:
                                getAllUsers(sc);
                                break;
                                case 5:
                                    System.out.println("Bye!");
                                    System.exit(0);
                                    break;
                default:
                                System.out.println("Wrong choice");

            }
        }


    }
/// ADD USER
    private static void addUser(Scanner sc) throws SQLException {
        System.out.println("Enter username: ");
        String name = sc.nextLine();
        System.out.println("Enter email: ");
        String email = sc.nextLine();

        String sql = "INSERT INTO users (name,email) VALUES (?,?)";
try(Connection con = DriverManager.getConnection(URL,USER,PASSWORD);
    PreparedStatement preparedStatement=con.prepareStatement(sql)){
    preparedStatement.setString(1, name);
            preparedStatement.setString(2, email);

            int rows = preparedStatement.executeUpdate();

            System.out.println("User added successfully"+rows);

}catch (SQLException e){
    System.out.println(e.getMessage());
}

    }


    /// VIEW ALL USERS
    private static void getAllUsers(Scanner sc) throws SQLException {
        String sql = "SELECT * FROM users";

        try(Connection con = DriverManager.getConnection(URL,USER,PASSWORD);
            Statement statement = con.createStatement();
            ResultSet resultSet = statement.executeQuery(sql)){
            while (resultSet.next()) {
                System.out.println("===========");
                System.out.println("ID: " + resultSet.getInt("id"));
                System.out.println("Username: " + resultSet.getString("name"));
                System.out.println("Email: " + resultSet.getString("email"));
                System.out.println("Created At: " + resultSet.getTimestamp("created_date"));

            }
            }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        }


        /// UPDATE USERS

    private static  void updateUser(Scanner sc) throws SQLException {

        System.out.println("Enter ID of the user you want to update: ");
        int id = sc.nextInt();
        System.out.println("Enter new name: ");
        String name = sc.nextLine();
        System.out.println("Enter new email: ");
        String email = sc.nextLine();


        String sql = "UPDATE users SET name=?,email=? WHERE id=?";

        try(Connection con = DriverManager.getConnection(URL,USER,PASSWORD);
            PreparedStatement preparedStatement = con.prepareStatement(sql)
        ){
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, email);

            preparedStatement.setInt(3, id);

            int rows = preparedStatement.executeUpdate();

            if(rows>0){
                System.out.println("User updated successfully");

            }else {
                System.out.println("User not found");
            }
        } catch (SQLException e){
            System.out.println(e.getMessage());
        }

    }

    private static void deleteUser(Scanner sc) throws SQLException {
        System.out.println("Enter ID of the user you want to delete: ");
        int id = sc.nextInt();


        String sql = "DELETE FROM users WHERE id=?";
        try(Connection con = DriverManager.getConnection(URL,USER,PASSWORD);
        PreparedStatement preparedStatement = con.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            int rows = preparedStatement.executeUpdate();
            if(rows>0){
                System.out.println("User deleted successfully");

            }else {
                System.out.println("User not found");
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    }
