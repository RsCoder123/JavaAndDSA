package SOLID.DependencyInversion;

public class MainDI {
    public static void main(String [] args){
        Notification notification = new EmailNotification();
        Employee employee = new Employee(notification);
        employee.notifyUser();
    }
}
