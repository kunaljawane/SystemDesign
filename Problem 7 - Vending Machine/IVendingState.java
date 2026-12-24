public interface IVendingState{
    public IVendingState insert(VendingMachine machine,int coin);
    public IVendingState selectItem(VendingMachine machine);
    public IVendingState dispense(VendingMachine machine);
    public IVendingState refill(VendingMachine machine,int quantity);
    public IVendingState returnCoin(VendingMachine machine);
    public String getStateName();

}