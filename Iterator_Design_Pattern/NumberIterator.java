import java.util.*;

public class NumberIterator implements Iterator<Integer>{
    
    LinkedList<Integer> list = new LinkedList<>();
    int idx=0;

    public NumberIterator(LinkedList<Integer> list) {
        this.list=list;
    }

    @Override
    public boolean hasNext(){
        return idx<list.size();
    }

    @Override
    public Integer next(){
        return list.get(idx++);
    }
}