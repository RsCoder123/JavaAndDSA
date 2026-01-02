package SerializationExample;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serial {
    public static void main(String[] args) throws IOException {
        Student student = new Student("rahul","rahul@gamil.com",1);
        FileOutputStream fos = new FileOutputStream("out.txt");
        ObjectOutputStream obj = new ObjectOutputStream(fos);
        obj.writeObject(student);
        obj.close();
        fos.close();
        System.out.println("object has inserted");
    }
}
