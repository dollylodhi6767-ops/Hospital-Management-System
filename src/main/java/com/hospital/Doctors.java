package com.hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Doctors {
    private Connection connection;

    public Doctors(Connection connection) {
        this.connection = connection;
    }

    public void viewDoctors(){
        String view_query = "SELECT * FROM doctors ";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(view_query);
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("DOCTORS: ");
            System.out.println("+--------+--------------------------+--------------------------+");
            System.out.println("| Dr. ID | NAME                     |    SPECIALIZATION        |");
            System.out.println("+--------+--------------------------+--------------------------+");
            while (resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String specialization = resultSet.getString("specialization");
                System.out.printf("|%-8s|%-26s|%-26s|",id,name,specialization);
                System.out.println();
            }
            System.out.println("+--------+--------------------------+--------------------------+");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

}
