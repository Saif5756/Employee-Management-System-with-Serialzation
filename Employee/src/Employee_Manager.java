import java.io.*;
import java.util.*;

public class Employee_Manager {
    private List<Employee> list;
    private final String FILE = "data.ser";

    public Employee_Manager() {
        list = load();
    }

    public void add(Employee e) {
        list.add(e);
        save();
    }

    public void show() {
        if (list.isEmpty()) System.out.println("No data.");
        else list.forEach(System.out::println);
    }

    private void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(list);
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private List<Employee> load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE))) {
            return (List<Employee>) ois.readObject();
        } catch (Exception ex) {
            return new ArrayList<>();
        }
    }
}