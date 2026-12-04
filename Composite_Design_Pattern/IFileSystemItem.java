public interface IFileSystemItem{
    
    public void openAll();
    public void ls();
    public String getName();
    public int getSize();
    public boolean isFolder();

}