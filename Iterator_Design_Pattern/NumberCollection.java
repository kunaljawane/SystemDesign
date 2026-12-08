import java.util.*;

public class NumberCollection implements Iterable<Integer>{

    LinkedList<Integer> numList = new LinkedList<>();

    public void addNumber(int num){
        numList.add(num);
    }

    @Override
    public Iterator<Integer> getIterator(){
        return new NumberIterator(numList);
    }

}