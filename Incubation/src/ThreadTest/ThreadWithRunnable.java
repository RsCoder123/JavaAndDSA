package ThreadTest;

class ThreadWithRunnable implements Runnable {

    public void run() {
        System.out.println("Thread started running..");
    }
    public static void main(String args[]) {
        ThreadWithRunnable mt = new ThreadWithRunnable();
        Thread t = new Thread(mt);
        t.start();
    }
}


