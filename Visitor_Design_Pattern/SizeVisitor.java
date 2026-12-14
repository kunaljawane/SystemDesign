public class SizeVisitor implements Ivisitor{

    @Override
    public void visit(TextFile t){
        System.out.println("Calculating size of Text File");
    }

    @Override
    public void visit(DocFile d){
        System.out.println("Calculating size of Doc File");
    }

    @Override
    public void visit(PdfFile p){
        System.out.println("Calculating size of PDF File");
    }

}