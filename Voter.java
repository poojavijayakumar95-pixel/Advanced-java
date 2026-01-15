package task3;

public class Voter {
 
	
	    int voterId;
	    String name;
	    int age;

	    // Parameterized Constructor
	    Voter(int voterId, String name, int age) throws Exception {

	        if (age < 18) {
	            throw new Exception("invalid age for voter");
	        }

	        this.voterId = voterId;
	        this.name = name;
	        this.age = age;
	    }

	    void display() {
	        System.out.println("Voter ID : " + voterId);
	        System.out.println("Name     : " + name);
	        System.out.println("Age      : " + age);
	    }
	}

	
	