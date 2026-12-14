public class EditVisitor implements Ivisitor{

    @Override
    public void visit(TextFile t){
        System.out.println("Editing Text file");
    }

    @Override
    public void visit(DocFile d){
        System.out.println("Editing Doc file");
    }

    @Override
    public void visit(PdfFile p){
        System.out.println("Editing PDF file");
    }

}