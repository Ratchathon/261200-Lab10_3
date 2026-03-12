public class Main {
    public static void main(String[] args) {

        Handler textHandler = new TextFileHandler("Text Handler");
        Handler docHandler = new DocumentFileHandler("Document Handler");
        Handler imageHandler = new ImageFileHandler("Image Handler");


        textHandler.setNext(docHandler);
        docHandler.setNext(imageHandler);


        File textFile = new File("README.txt", "text", "/home/docs");
        File docFile = new File("Document.doc", "document", "/home/docs");
        File imageFile = new File("Picture.jpg", "image", "/home/images");
        File audioFile = new File("Song.mp3", "audio", "/home/audio");


        System.out.println("--- Processing Files ---");

        System.out.println("Testing text file:");
        textHandler.process(textFile);

        System.out.println("\nTesting document file:");
        textHandler.process(docFile);

        System.out.println("\nTesting image file:");
        textHandler.process(imageFile);

        System.out.println("\nTesting audio file (Unsupported):");
        textHandler.process(audioFile);
    }
}