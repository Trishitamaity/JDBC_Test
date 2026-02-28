package DAO;
import exception.InvalidStudentDataException;

public interface StudentDAO {
	void add_student() throws InvalidStudentDataException;
	void display_student();
	void update_student() throws InvalidStudentDataException;
	void remove_student();
}