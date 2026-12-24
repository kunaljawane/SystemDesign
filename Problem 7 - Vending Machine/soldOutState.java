public class soldOutState implements IVendingState{

    String name = "Sold out state";

    @Override
    public IVendingState insert(VendingMachine machine,int coin){
        System.out.println("Cant perform operation Machine in sold out state");
        return machine.getSoldOutState();
    }

    @Override
    public IVendingState selectItem(VendingMachine machine){
        System.out.println("Cant perform operation Machine in sold out state");
        return machine.getSoldOutState();
    }
    @Override
    public IVendingState dispense(VendingMachine machine){
        System.out.println("Cant perform operation Machine in sold out state");
        return machine.getSoldOutState();
    }

    @Override
    public IVendingState refill(VendingMachine machine,int quantity){
        System.out.println("Adding items to Machine");
        machine.setItemCount(quantity);
        return machine.getNoCoinState();
    }

    @Override
    public IVendingState returnCoin(VendingMachine machine){
        System.out.println("Cant perform operation Machine in sold out state");
        return machine.getSoldOutState();
    }

    @Override
    public String getStateName(){
        return name;
    }
}