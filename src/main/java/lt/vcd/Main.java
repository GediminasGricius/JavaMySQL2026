package lt.vcd;

import java.sql.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static Scanner in;
    private static Connection conn;

    private static void showRecords(){
        ResultSet rs= null;
        try {
            rs = conn.prepareStatement("SELECT * FROM students").executeQuery();
            while(rs.next()) {
                int id=rs.getInt("id");
                String name=rs.getString("name");
                String surname=rs.getString("surname");
                System.out.println(id+"\t "+name+"\t "+surname);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private  static void addRecord(){
        try {
            System.out.print("Please enter a name: ");
            String tname=in.next();
            System.out.print("Please enter a surname: ");
            String tsurname=in.next();

            PreparedStatement ps= null;
            ps = conn.prepareStatement("INSERT INTO students (name, surname) VALUES (? , ?)");

            ps.setString(1, tname);
            ps.setString(2, tsurname);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    static void main() {
        /*
        DB:       students2026
        user:     userStudents2026
        password: LabasRytas+
        port:     3306
        table:    students
         */
        in=new Scanner(System.in);

        String connctionUrl="jdbc:mysql://localhost:3306/students2026?serverTimezone=UTC";
        try {
            conn= DriverManager.getConnection(connctionUrl, "userStudents2026", "LabasRytas+");
            System.out.println("Successfully connected to the DB");

            while (true){
                System.out.println("\n\n");
                System.out.println("1. Show students");
                System.out.println("2. Add new student");
                System.out.println("3. Update student");
                System.out.println("4. Delete student");
                System.out.println("5. Exit");
                System.out.print("Choose what you want to do (1-5): ");
                int op=in.nextInt();

                switch (op){
                    case 1:
                        showRecords();
                        break;
                    case 2:
                        addRecord();
                        break;
                    case  3:
                        break;
                    case 4:
                        break;
                    case 5:
                        return;

                }
            }










        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
