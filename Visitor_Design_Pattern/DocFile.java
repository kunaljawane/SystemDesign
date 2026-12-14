public class DocFile implements Document{
    @Override
    public void aceept(Ivisitor v){
        v.visit(this);
    }
}