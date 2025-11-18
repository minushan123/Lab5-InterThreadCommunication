class JointAccount {
    private int balance = 50000;
    public synchronized void withdraw(String user, int amount) {
        if (balance >= amount) {
            System.out.println(user + " is withdrawing: " + amount);
            balance -= amount;
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println(user + " attempted to withdraw " + amount + " but insufficient balance.");
        }
    }
}