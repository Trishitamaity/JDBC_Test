package DAO;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import exception.InvalidStudentDataException;

public class MySQLStudentDAO implements StudentDAO {
	@Override
	public void add_student() throws InvalidStudentDataException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student id");
		int id = sc.nextInt();
		System.out.println("Enter Student name");
		String name = sc.next();
		System.out.println("Enter Student email");
		String email = sc.next();
		System.out.println("Enter Student age");
		int age = sc.nextInt();
		System.out.println("Enter Student mobile_number");
		long mobile_number = sc.nextLong();
		if (name == null || name.trim().isEmpty() || name.matches("\\d+")) {
	        throw new InvalidStudentDataException("Name cannot be empty or numeric");
	    }
	    if (email == null || !email.contains("@")) {
	        throw new InvalidStudentDataException("Invalid email format");
	    }
	    if (age <= 0) {
	        throw new InvalidStudentDataException("Age must be a positive number");
	    }
	    if (String.valueOf(mobile_number).length() != 10) {
	        throw new InvalidStudentDataException("Mobile number must contain exactly 10 digits");
	    }
		String insert = "insert into student_details(Student_name, Student_email, Student_age, Student_mobile_number) values (?, ?, ?, ?)";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class loaded successfully");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/student?user=root&password=root");
			System.out.println("Connection successfully");
			PreparedStatement ps = connection.prepareStatement(insert);
			System.out.println("Before setting values: " + ps);
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setInt(3, age);
			ps.setLong(4, mobile_number);
			System.out.println("After setting values: " + ps);
			System.out.println("Platform created");
			int result = ps.executeUpdate();
			if(result != 0) {
				System.out.println("Data inserted successfully");
			}else {
				System.out.println("No data inserted");
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public void display_student() {
		String select = "select * from student_details";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class loaded successfully");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/student?user=root&password=root");
			System.out.println("Connection successfully");
			PreparedStatement ps = connection.prepareStatement(select);
			ResultSet resultset = ps.executeQuery();
			while(resultset.next()) {
				System.out.println("Student id : " + resultset.getInt("Student_id"));
				System.out.println("Student name : " + resultset.getString("Student_name"));
				System.out.println("Student email : " + resultset.getString("Student_email"));
				System.out.println("Student age : " + resultset.getInt("Student_age"));
				System.out.println("Employee mobile number : " + resultset.getLong("Student_mobile_number"));
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public void update_student() throws InvalidStudentDataException {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter student email :");
        String email = sc.next();
        System.out.println("Enter student mobile_number :");
        long mobile_number = sc.nextLong();
        if (email == null || !email.contains("@")) {
	        throw new InvalidStudentDataException("Invalid email format");
	    }
	    if (String.valueOf(mobile_number).length() != 10) {
	        throw new InvalidStudentDataException("Mobile number must contain exactly 10 digits");
	    }
        String update = "update student_details set Student_email = ? where Student_mobile_number = ?";
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class loaded successfully");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/student?user=root&password=root");
			System.out.println("Connection successfully");
			PreparedStatement ps = connection.prepareStatement(update);
			ps.setString(1, email);
			ps.setLong(2, mobile_number);
			ps.executeUpdate();
			System.out.println("Email updated successfully");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public void remove_student() {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter student id :");
        int id = sc.nextInt();
		String delete = "delete from student_details where Student_id = ?";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class loaded successfully");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/student?user=root&password=root");
			System.out.println("Connection successfully");
			PreparedStatement ps = connection.prepareStatement(delete);
			ps.setInt(1, id);
			ps.executeUpdate();
			System.out.println("Deleted successfully");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}