package task3;

public class VoterTest {
    public static void main(String[] args) {
        try {
            Voter v1 = new Voter(1, "Abishek", 20);
            v1.display();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

