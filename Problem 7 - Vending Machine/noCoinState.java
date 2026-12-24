public class noCoinState implements IVendingState{

    String name = "No Coin State";

    @Override
    public IVendingState insert(VendingMachine machine,int coin){
        machine.setInsertedCoin(coin);
        System.out.println("Coin inseted..Current Balance - ₹"+Integer.toString(coin));
        return machine.getHasCoinState();
    }

    @Override
    public IVendingState selectItem(VendingMachine machine){
        System.out.println("Please insert coin first");
        return machine.getNoCoinState();
    }
    @Override
    public IVendingState dispense(VendingMachine machine){
        System.out.println("Please insert coin first");
        return machine.getNoCoinState();
    }

    @Override
    public IVendingState refill(VendingMachine machine,int quantity){
        System.out.println("Refilling Machine...");
        machine.incrementCount(quantity);
        System.out.println("Current count -"+machine.getItemCount());
        return machine.getNoCoinState();
    }

    @Override
    public IVendingState returnCoin(VendingMachine machine){
        System.out.println("Please insert coin first");
        return machine.getNoCoinState();
    }

    @Override
    public String getStateName(){
        return name;
    }
}