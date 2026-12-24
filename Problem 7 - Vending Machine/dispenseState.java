public class dispenseState implements IVendingState{

    String name = "Dispense state";

    @Override
    public IVendingState insert(VendingMachine machine,int coin){
        System.out.println("Cannot insert in dispese State");
        return machine.getDispenseState();
    }

    @Override
    public IVendingState selectItem(VendingMachine machine){
        System.out.println("Cannot select in dispese State");
        return machine.getDispenseState();
    }

    @Override
    public IVendingState dispense(VendingMachine machine){
        System.out.println("Dispensing Item");
        machine.setItemCount(machine.getItemCount()-1);
        if(machine.getItemCount()<=0){
            return machine.getSoldOutState();
        }
        return machine.getNoCoinState();
    }

    @Override
    public IVendingState refill(VendingMachine machine,int quantity){
        System.out.println("Cannot refill in dispese State");
        return machine.getDispenseState();
    }

    @Override
    public IVendingState returnCoin(VendingMachine machine){
        System.out.println("Cannot return coin in dispese State");
        return machine.getDispenseState();
    }

    @Override
    public String getStateName(){
        return name;
    }
}