package SOLID.DependencyInversion;

public class Employee{
    private Notification notification;
    public Employee(Notification notification){
        this.notification = notification;
    }
    public void notifyUser(){
        notification.notification();
    }
}
