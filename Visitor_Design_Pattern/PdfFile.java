public class PdfFile implements Document{
    @Override
    public void aceept(Ivisitor v){
        v.visit(this);
    }
}