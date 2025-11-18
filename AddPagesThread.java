class AddPagesThread extends Thread {
    Printer pr;
    int pages;

    AddPagesThread(Printer pr, int pages) {
        this.pr = pr;
        this.pages = pages;
    }

    public void run() {
        try { Thread.sleep(2000); } catch (Exception e) {}
        pr.addPages(pages);
    }
}