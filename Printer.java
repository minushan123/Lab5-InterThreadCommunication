class Printer {
    private int pages = 10;

    public synchronized void addPages(int p) {
        pages += p;
        System.out.println("Pages added: " + p + ", Total pages: " + pages);
        notify();
    }

    public synchronized void printPages(int p) {
        System.out.println("Requested to print: " + p + " pages");
        while (pages < p) {
            System.out.println("Not enough pages. Waiting...");
            try { wait(); } catch (Exception e) {}
        }
        pages -= p;
        System.out.println("Printed: " + p + " pages, Remaining: " + pages);
    }
}