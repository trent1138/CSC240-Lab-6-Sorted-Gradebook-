
public class Student implements Comparable<Student> {
    private String firstName;
    private String lastName;
    private int testScore;

    
    public Student(String firstName, String lastName, int score) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.testScore = score;
    }

    
    public String getFirstName() {
        return firstName;
    }

    
    public String getLastName() {
        return lastName;
    }

    
    public int getScore() {
        return testScore;
    }

    
    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.testScore, other.testScore);
    }

    
    @Override
    public String toString() {
        return firstName + " " + lastName + " " + testScore;
    }
}
