package ThreadTest;

    public class MyThread extends Thread {

        public void run() {
            System.out.println("Thread started running..");
        }
        public static void main( String args[] ) {
            System.out.println("Main Thread started running..");
            MyThread mt = new  MyThread();
            mt.start();
        }

}
