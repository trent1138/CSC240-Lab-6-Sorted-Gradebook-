public class Gradebook {
    private Student[] students;
    private int count;

    
    public Gradebook(int size) {
        students = new Student[size];
        count = 0;
    }

    public void addStudent(Student student) {
        if (count < students.length) {
            students[count] = student;
            count++;
        }
    }

    
    public void displayStudents() {
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }
    }
    
    
    public void sortStudents() {
        Sorting.selectionSort(students);
    }

    
    public Student[] getStudents() {
        return students;
    }
}