package com.hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Appointments {
    private Connection connection;
    private Scanner scanner;

    public Appointments(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void bookAppointment(){
        System.out.print("Enter Patient ID: ");
        int patientID = scanner.nextInt();
        System.out.print("Enter Doctor ID: ");
        int doctorID = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
        String date = scanner.next();

        try{
            if (getdoctor(doctorID) && getPatient(patientID)) {
                if (checkDoctorAvailablity(doctorID,date)) {
                    String add_query = "INSERT INTO appointments(patient_id, doctors_id, appointment_date) VALUES(?, ?, ?)";
                    PreparedStatement preparedStatement = connection.prepareStatement(add_query);
                    preparedStatement.setInt(1, patientID);
                    preparedStatement.setInt(2, doctorID);
                    preparedStatement.setString(3, date);

                    int affectedRows = preparedStatement.executeUpdate();
                    if (affectedRows > 0) {
                        System.out.println("Appointment booked successfully...");
                    } else {
                        System.out.println("Failed to book Appointment");
                    }
                }else {
                    System.out.println("Doctor not available on this date!!");
                }
            }else {
                System.out.println("Either Doctor or Patient doesn't exists!!! ");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    private boolean checkDoctorAvailablity(int doctorID, String date) {
        String query = "SELECT count(*) FROM appointments where doctors_id = ? and appointment_date = ? ";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, doctorID);
            preparedStatement.setString(2, date);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                int count = resultSet.getInt(1);
                if (count == 0){
                    return true;
                }else {
                    return false;
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public void viewAppointment(){
        String view_query = "SELECT * FROM appointments ";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(view_query);
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("APPOINTMENTS: ");
            System.out.println("+--------+-------------+------------+---------------+");
            System.out.println("| ID     | PATIENT ID  | DOCTOR ID  | DATE          |");
            System.out.println("+--------+-------------+------------+---------------+");
            while (resultSet.next()){
                int id = resultSet.getInt("id");
                int id1 = resultSet.getInt("patient_id");
                int id2 = resultSet.getInt("doctors_id");
                String date = resultSet.getString("appointment_date");
                System.out.printf("|%-8s|%-12s|%-13s|%-15s|",id,id1,id2,date);
                System.out.println();
            }
            System.out.println("+--------+-------------+------------+---------------+");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public boolean getPatient(int id){
        String query = "SELECT * FROM patients WHERE id = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            return resultSet.next();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    public boolean getdoctor(int id){
        String query = "SELECT * FROM doctors WHERE id = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            return resultSet.next();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
