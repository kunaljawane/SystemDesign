

public class TransactionManager{
    DatabaseMemento backup;

    TransactionManager(){
        backup=null;
    }

    void beginTransaction(Database db){
        if(backup!=null){
            backup=null;
        }
        backup=db.createMemento();
    }

    void commitTransation(){
        backup=null;
    }

    void rollbackTransaction(Database db){
    System.out.println("Txn rolling back");

    if(backup != null){
        db.restoreMemento(backup);
        backup = null;
    } else {
        System.out.println("No backup available");
    }
}



}