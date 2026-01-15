package task3;



public class StudentTest {
	
		
		    public static void main(String[] args) {
		    	try {
		    	    Student s1 = new Student(101, "Pooja", 20, "Computer Science");
		    	    s1.display();
		    	} catch (Exception e) {
		    	    System.out.println(e.getMessage());
		    	}

		    }
}		    


