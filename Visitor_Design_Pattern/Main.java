

public class Main{
    public static void main(String[] args) {
        System.out.println("Welcome to DocAssist");

        Document txt = new TextFile();
        txt.aceept(new EditVisitor());
        txt.aceept(new CompressVisitor());

        Document doc = new DocFile();
        doc.aceept(new SizeVisitor());

    }
}