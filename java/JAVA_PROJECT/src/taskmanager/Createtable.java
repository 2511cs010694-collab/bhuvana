package taskmanager;

import java.sql.Connection;
import java.sql.Statement;

public class Createtable {

    public static void main(String[] args) throws Exception {

        Connection c = DBConnection.getConnection();

        String database = """
        "CREATE TABLE Todolist (" +
                "id INT PRIMARY KEY, " +
                "Task VARCHAR(200), " +
                "Status VARCHAR(50))
                
                """;
                "CREATE TABLE Todolist (" +
                "id INT PRIMARY KEY, " +
                "Task VARCHAR(200), " +
                "Status VARCHAR(50))";

        Statement s = c.createStatement();

        s.executeUpdate(database);

        System.out.println("Table Created");
    }
}