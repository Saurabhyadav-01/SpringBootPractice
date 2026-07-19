package com.saurabh.jdbc.skyJdbc;
import java.sql.*;

public class StudentRepository {
    public void getStudent (int id){
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String password = "Saurabh9919@";

        String sql = " SELECT * FROM student WHERE id = ?";



        try {
            Connection connection = DriverManager.getConnection(url, user, password);
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            System.out.println("Connection successful: " + connection);

            preparedStatement.setInt(1,id);
            ResultSet resultSet =  preparedStatement.executeQuery();

            while (resultSet.next()){
                System.out.println(resultSet.getInt("id"));
                System.out.println(resultSet.getString("name"));
                System.out.println(resultSet.getInt("roll_no"));
                System.out.println(resultSet.getString("subject"));
                System.out.println("________________");
            }




        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}