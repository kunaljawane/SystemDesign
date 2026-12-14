public interface Ivisitor{
    public void visit(TextFile t);
    public void visit(DocFile d);
    public void visit(PdfFile p);
}