import java.util.*;

public class Folder implements IFileSystemItem{

    String name;
    

    public ArrayList<IFileSystemItem> list = new ArrayList<>();

    public Folder(String name){
        this.name=name;             
    }

    public void add(IFileSystemItem curr){
        list.add(curr);
    }

    @Override
    public void openAll(){
        System.out.println("++"+name);
        for(IFileSystemItem item: list){
            item.openAll();
        }
    }

    @Override
    public void ls(){
        for(IFileSystemItem item: list){
            item.ls();
        }
    }

    @Override
    public String getName(){
        if(isFolder()){
            return name+"+";
        }
        return name;
    }

    @Override
    public int getSize(){
        int totalSize=0;
        for(IFileSystemItem item: list){
            totalSize+=item.getSize();
        }
        return totalSize;
    }

    @Override
    public boolean isFolder(){
        return true;
    }


}