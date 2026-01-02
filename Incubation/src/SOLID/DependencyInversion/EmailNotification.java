package SOLID.DependencyInversion;


public class EmailNotification implements Notification {
    public void notification(){
       System.out.println("email notification is on");
    }
}

