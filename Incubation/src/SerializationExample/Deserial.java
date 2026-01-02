package SerializationExample;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserial {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        FileInputStream fis = new FileInputStream("out.txt");
        ObjectInputStream obj = new ObjectInputStream(fis);
        Student student = (Student) obj.readObject();
        System.out.println(student.toString());
    }
}
