package Java8Test.StreamAPI;

import java.util.List;
import java.util.stream.Collectors;

public class StudentMain {
    public static void main(String[] args) {
        List<Student> list = List.of(new Student("rahul singh","26"),new Student("rahul singh","26"));
       List<StudentDummy> res =  list.stream().map(student -> {
            String [] st = student.getName().split(" ");
            String first = st[0];
            String sec = st[1];
            return new StudentDummy(first,sec);
        }).collect(Collectors.toList());
       System.out.println(res);
    }
}
