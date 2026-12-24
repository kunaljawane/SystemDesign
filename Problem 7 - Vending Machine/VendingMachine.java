
public class VendingMachine {

    IVendingState currentState;
    int itemCount;
    int itemPrice;
    int insertedCoin;

    IVendingState noCoinState;
    IVendingState hasCoinState;
    IVendingState dispenseState;
    IVendingState soldOutState;

    public VendingMachine(int itemCount, int itemPrice) {
        this.itemCount = itemCount;
        this.itemPrice = itemPrice;
        noCoinState = new noCoinState();
        hasCoinState = new hasCoinState();
        dispenseState = new dispenseState();
        soldOutState = new soldOutState();

        if (itemCount > 0) {
            currentState = noCoinState;
        } else {
            currentState = soldOutState;
        }

    }

    public void insert(int coin) {
        currentState = currentState.insert(this, coin);
    }

    public void selectItem() {
        currentState = currentState.selectItem(this);
    }

    public void dispense() {
        currentState = currentState.dispense(this);
    }

    public void refill(int quantity) {
        currentState = currentState.refill(this, quantity);
    }

    public void returnCoin() {
        currentState = currentState.returnCoin(this);
    }

    public String getStateName() {
        return currentState.getStateName();
    }

    public void printStatus() {
        System.out.println("\nVending Machine Current Status");
        System.out.println("Item Remaining - " + itemCount);
        System.out.println("Item price - " + itemPrice);
        System.out.println("Inserted Coin - " + insertedCoin);

    }

    public void incrementCount(int count){
        itemCount+=count;
    }

    public int getItemCount() {
        return itemCount;
    }

    public int getItemPrice() {
        return itemPrice;
    }

    public int getInsertedCoin() {
        return insertedCoin;
    }

    public IVendingState getNoCoinState() {
        return noCoinState;
    }

    public IVendingState getHasCoinState() {
        return hasCoinState;
    }

    public IVendingState getDispenseState() {
        return dispenseState;
    }

    public IVendingState getSoldOutState() {
        return soldOutState;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }

    public void setItemPrice(int itemPrice) {
        this.itemPrice = itemPrice;
    }

    public void setInsertedCoin(int insertedCoin) {
        this.insertedCoin = insertedCoin;
    }

    public void setNoCoinState(IVendingState noCoinState) {
        this.noCoinState = noCoinState;
    }

    public void setHasCoinState(IVendingState hasCoinState) {
        this.hasCoinState = hasCoinState;
    }

    public void setDispenseState(IVendingState dispenseState) {
        this.dispenseState = dispenseState;
    }

    public void setSoldOutState(IVendingState soldOutState) {
        this.soldOutState = soldOutState;
    }

}
