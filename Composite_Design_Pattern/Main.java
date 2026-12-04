public class Main {

    public static void main(String[] args) {

        Folder root = new Folder("root");

        File file1 = new File("File1.txt", 2);
        File file2 = new File("File2.txt", 3);

        Folder documents = new Folder("Documents");

        documents.add(new File("Resume.pdf", 5));
        documents.add(new File("Notes.txt", 4));

        root.add(file1);
        root.add(file2);
        root.add(documents);

        System.out.println("---- Open All ----");
        root.openAll();

        System.out.println("\n---- List Files ----");
        root.ls();

        System.out.println("\nTotal Size: " + root.getSize());
    }
}