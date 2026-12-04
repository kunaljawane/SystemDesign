public class File implements IFileSystemItem{

    String name;
    int size;

    public File(String name,int size){
        this.name=name;
        this.size=size;
    }

    @Override
    public void openAll(){
        System.out.println(name);
    }

    @Override
    public void ls(){
        System.out.println(name);
    }

    @Override
    public String getName(){
        return name;
    }

    @Override
    public int getSize(){
        return size;
    }

    @Override
    public boolean isFolder(){
        return false;
    }


}