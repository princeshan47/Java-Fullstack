class MyThread extends Threads {
public void run() {
for (int i = 1; 1<=5; i++) {
System.out.println(i + "executed by" + Thread.currentThread().getName());
}
}
}
public class ThreadExample {
public static void main(String[] args) {
MyThread t1= new MyThread();
t1.start();
}
}
