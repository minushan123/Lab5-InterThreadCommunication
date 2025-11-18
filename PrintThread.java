class PrintThread extends Thread {
    Printer pr;
    int pages;

    PrintThread(Printer pr, int pages) {
        this.pr = pr;
        this.pages = pages;
    }

    public void run() {
        pr.printPages(pages);
    }
}