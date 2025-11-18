class UserThread extends Thread {
    JointAccount acc;
    String user;
    int amount;

    UserThread(JointAccount acc, String user, int amount) {
        this.acc = acc;
        this.user = user;
        this.amount = amount;
    }

    public void run() {
        acc.withdraw(user, amount);
    }
}