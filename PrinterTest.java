class PrinterTest {
    public static void main(String[] args) {
        Printer pr = new Printer();

        PrintThread t1 = new PrintThread(pr, 15);
        AddPagesThread t2 = new AddPagesThread(pr, 10);

        t1.start();
        t2.start();
    }
}