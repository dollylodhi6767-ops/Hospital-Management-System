package com.hospital;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class Hospital {
        private static final String url = "jdbc:mysql://localhost:3306/hospital_system";

        private static final String username = "root";

        private static final String password = "Doll@123";

        public static void main (String[]args){
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } catch (ClassNotFoundException e) {
                System.out.println(e.getMessage());
            }
            try {

                Connection connection = DriverManager.getConnection(url, username, password);
                Scanner scanner = new Scanner(System.in);
                patient patient = new patient(connection,scanner);
                Doctors doctors = new Doctors(connection);
                Appointments appointments = new Appointments(connection,scanner);
                while (true){
                    System.out.println("=================================( HOSPITAL MANAGEMENT SYSTEM )===================================");
                    System.out.println("1. Add Patients");
                    System.out.println("2. View Patients");
                    System.out.println("3. View Doctors");
                    System.out.println("4. Book Appointment");
                    System.out.println("5. View Appointments");
                    System.out.println("6. Exit");
                    System.out.println("Enter your choice: ");
                    int choice = scanner.nextInt();
                    switch (choice){
                        case 1:
                            patient.addPatient();
                            System.out.println();
                            break;
                        case 2:
                            patient.viewPatient();
                            System.out.println();
                            break;
                        case 3:
                            doctors.viewDoctors();
                            System.out.println();
                            break;
                        case 4:
                            appointments.bookAppointment();
                            System.out.println();
                            break;
                        case 5:
                            appointments.viewAppointment();
                            System.out.println();
                            break;
                        case 6: {
                            System.out.print("Exiting System");
                            int i = 5;
                            while (i != 0) {
                                System.out.print(".");
                                Thread.sleep(500);
                                i--;
                            }
                            System.out.println();
                            System.out.println("Thank You For Using Hospital Management system!!");
                            return;
                        }
                        default:
                            System.out.println("Enter valid choice");
                    }

                }


            }catch (SQLException e){
                e.printStackTrace();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }