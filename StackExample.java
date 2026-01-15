package task3;
import java.util.Stack;


public class StackExample {
	
	    Stack<Integer> stack = new Stack<>();

	    // Push element
	    void pushElement(int value) {
	        stack.push(value);
	        System.out.println(value + " pushed into stack");
	    }

	    // Pop element
	    void popElement() {
	        if (!stack.isEmpty()) {
	            System.out.println("Popped element: " + stack.pop());
	        } else {
	            System.out.println("Stack is empty");
	        }
	    }

	    public static void main(String[] args) {
	        StackExample se = new StackExample();

	        se.pushElement(10);
	        se.pushElement(20);
	        se.pushElement(30);

	        se.popElement();
	        se.popElement();
	    }
	}


