class Bank {
private int balance = 5000;
public synchronized void showBalance() {
System.out.println(Thread.currentThread().getName() + " checking balance: " + balance);
}
}

