import java.util.*;

public class Board{
    ArrayList<ArrayList<Symbol>> grid;
    int size;
    Symbol empty;

    public Board(int s) {
        this.size=s;
        empty = new Symbol('-');
        grid = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            ArrayList<Symbol> row = new ArrayList<>();

            for (int j = 0; j < size; j++) {
                row.add(empty);
            }

            grid.add(row);
        }
    }


    public boolean isCellEmpty(int row,int col){
        if(row<0 || col<0 || row>=size || col>=size){
            System.out.println("Invalid row or col");
            return false;
        }

        return grid.get(row).get(col)==empty;
    }

    public Symbol getCell(int i,int j){
        return grid.get(i).get(j);
    }

    public boolean placeMark(int row,int col ,Symbol mark){
        if(row<0 || col<0 || row>=size || col>=size){
            System.out.println("Invalid row or col");
            return false;
        }
        if(!isCellEmpty(row,col)){
            System.out.println("Cell is not empty");
            return false;
        }
        grid.get(row).set(col, mark);
        System.out.println("Symbol added");
        return true;
    }

    public int getSize(){
        return size;
    }

    public Symbol getEmptyCell(){
        return empty;
    }

    public void display(){
        System.out.println(grid);
    }


    
}