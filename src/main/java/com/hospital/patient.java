package com.hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class patient {

        private Connection connection;
        private Scanner scanner;

    public patient(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void addPatient(){
        scanner.nextLine();
        System.out.print("Enter Patient Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Patient Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Patient Gender: ");
        String gender = scanner.nextLine();

        try{
            String add_query = "INSERT INTO patients(name, age, gender) VALUES(?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(add_query);
            preparedStatement.setString(1,name);
            preparedStatement.setInt(2,age);
            preparedStatement.setString(3,gender);

            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows > 0){
                System.out.println("Patient added successfully...");
            }else {
                System.out.println("Failed to add Patient");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void viewPatient(){
        String view_query = "SELECT * FROM patients ";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(view_query);
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("PATIENTS: ");
            System.out.println("+--------+--------------------------+---------+----------------+");
            System.out.println("| ID     | NAME                     | AGE     | GENDER         |");
            System.out.println("+--------+--------------------------+---------+----------------+");
            while (resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                String gender = resultSet.getString("gender");
                System.out.printf("|%-8s|%-26s|%-9s|%-16s|",id,name,age,gender);
                System.out.println();
            }
            System.out.println("+--------+--------------------------+---------+----------------+");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

}
