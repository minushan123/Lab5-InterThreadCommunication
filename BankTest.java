class BankTest {
    public static void main(String[] args) {
        JointAccount acc = new JointAccount();

        UserThread A = new UserThread(acc, "User A", 45000);
        UserThread B = new UserThread(acc, "User B", 20000);

        A.start();
        B.start();
    }
}