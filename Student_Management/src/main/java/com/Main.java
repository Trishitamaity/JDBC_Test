package com;
import Model.Student;
import DAO.MySQLStudentDAO;
import exception.InvalidStudentDataException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws InvalidStudentDataException {
		MySQLStudentDAO student = new MySQLStudentDAO();
		Scanner sc = new Scanner(System.in);
		boolean running = true;
		while(running) {
			System.out.println("1. Add student");
			System.out.println("2. View student");
			System.out.println("3. Update student");
			System.out.println("4. Delete student");
			System.out.println("5. Exit");
			System.out.println("Enter your choice : ");
			int choice = sc.nextInt();
			switch(choice) {
			case 1:
				student.add_student();
				break;
			case 2:
				student.display_student();
				break;
			case 3:
				student.update_student();
				break;
			case 4:
				student.remove_student();
				break;
			case 5:
			    System.out.println("Exiting program...");
			    running = false;
			    break;
			default:
				System.out.println("Invalid choice");
			}	
		}
	}
}
