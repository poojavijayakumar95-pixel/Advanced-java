package task3;
import java.util.HashMap;

public class StudentGrades {
	

	    HashMap<String, Integer> map = new HashMap<>();

	    // Add student
	    void addStudent(String name, int grade) {
	        map.put(name, grade);
	        System.out.println("Student added");
	    }

	    // Remove student
	    void removeStudent(String name) {
	        map.remove(name);
	        System.out.println("Student removed");
	    }

	    // Display grade
	    void displayGrade(String name) {
	        if (map.containsKey(name)) {
	            System.out.println(name + "'s Grade: " + map.get(name));
	        } else {
	            System.out.println("Student not found");
	        }
	    }

	    public static void main(String[] args) {
	        StudentGrades sg = new StudentGrades();

	        sg.addStudent("Pooja", 85);
	        sg.addStudent("Abishek", 90);

	        sg.displayGrade("Pooja");
	        sg.removeStudent("Abishek");
	    }
	}


