public class StudentRecord {
    private String firstName;
    private String lastName;
    private String department;
    private int studentId;

    public StudentRecord(String firstName, String lastName, String department, int studentId) {
         if (firstName == null || lastName == null || department == null) {
            throw new IllegalArgumentException("Fields cannot be null");
        }
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.studentId = studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getDepartment() {
        return department;
    }

    public int getStudentId() {
        return studentId;
    }

    @Override
    public String toString() {
        return "ID: " + studentId +
               ", Name: " + firstName + " " + lastName +
               ", Dept: " + department;
    }
}
