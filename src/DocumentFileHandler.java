public class DocumentFileHandler implements Handler {
    private Handler next;
    private String handlerName;

    public DocumentFileHandler(String name) { this.handlerName = name; }

    @Override
    public void setNext(Handler nextHandler) { this.next = nextHandler; }

    @Override
    public void process(File file) {
        if (file.getFileType().equals("document")) {
            System.out.println("Process by " + handlerName + ": " + file.getFileName());
        } else if (next != null) {
            next.process(file);
        } else {
            System.out.println("File not supported: " + file.getFileName());
        }
    }
}