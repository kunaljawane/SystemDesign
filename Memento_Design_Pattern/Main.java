public class Main{
    public static void main(String[] args) {
        Database db = new Database();
        TransactionManager txn = new TransactionManager();

        txn.beginTransaction(db);
        db.insert("Kunal", "Oracle");
        db.insert("Sakshi", "OpenGOV");

        txn.commitTransation();

        db.displayDb();

        txn.beginTransaction(db);
        db.insert("Vishnu", "Mini Orange");
        db.insert("Piyush", "RIA C");

      //  db.displayDb();

        txn.rollbackTransaction(db);
        db.displayDb();



    }
}