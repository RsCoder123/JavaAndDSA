package Java8Test.StreamAPI;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EmployeeMain {
    public static void main(String[] args) {
        Stream<Employee> stream = Stream.of(new Employee("rahul",28,20000.00),
                new Employee("neha",30,40000.00),
                new Employee("ashish",34,30000.00),
                new Employee("deepak",21,60000.00),
                new Employee("shubham",25,70000.00));
      List<String> list =   stream.filter(emp ->emp.getAge()> 29).filter(emp->emp.getSalary()>29000)
                .map(emp -> emp.getName()).collect(Collectors.toList());
      System.out.println(list);
    }
}
