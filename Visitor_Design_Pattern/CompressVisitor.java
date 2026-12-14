public class CompressVisitor implements Ivisitor{

    @Override
    public void visit(TextFile t){
        System.out.println("Compressing Text file");
    }

    @Override
    public void visit(DocFile d){
        System.out.println("Compressing Doc file");
    }

    @Override
    public void visit(PdfFile p){
        System.out.println("Compressing PDF file");
    }

}