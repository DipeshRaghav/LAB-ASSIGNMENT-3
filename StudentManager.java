import java.util.*;
public class StudentManager {
    private Map<Integer, Student> map = new HashMap<>();
    public void addStudent(Student s) throws IllegalArgumentException {
        if (s.getName() == null || s.getName().isBlank()) throw new IllegalArgumentException("Name required");
        if (s.getRollNo() <= 0) throw new IllegalArgumentException("Invalid roll no");
        if (map.containsKey(s.getRollNo())) throw new IllegalArgumentException("Duplicate roll no");
        // simulate loading with thread
        Thread t = new Thread(new Loader("Loading"));
        t.start();
        try { t.join(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        map.put(s.getRollNo(), s);
    }
    public Student getStudent(int rollNo) throws StudentNotFoundException {
        Student s = map.get(rollNo);
        if (s==null) throw new StudentNotFoundException("Student not found: " + rollNo);
        return s;
    }
    public List<Student> getAll(){ return new ArrayList<>(map.values()); }
}
