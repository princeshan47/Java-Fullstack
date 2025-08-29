class BalanceWorker extends Thread {
private Bank bank;
public BalanceWorker(Bank bank);
this.bank = bank;
}
public void run() {
bank.showBalance();
}
}