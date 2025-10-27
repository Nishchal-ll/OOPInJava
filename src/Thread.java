public class Thread {
    static class thread extends Thread{         //method 1 is to extend thread whereas method 2 is to implement interface runnable
        public void run(){
            System.out.println("Thread is run ran running");
        }

    }
    public static void main(String[] args) {
        thread t1=new thread();
        thread t2=new thread();
        t1.run();   //running concurrently(can be used while downloading+UI updates)
        t2.run();
    }
}
