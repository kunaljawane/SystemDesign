
public class hasCoinState implements IVendingState {

    String name = "Has Coin State";

    @Override
    public IVendingState insert(VendingMachine machine, int coin) {
        int currentCoint = machine.getInsertedCoin();
        machine.setInsertedCoin(currentCoint + coin);
        System.out.println("Coin inserted -₹" + Integer.toString(machine.getInsertedCoin()));
        return machine.getHasCoinState();
    }

    @Override
    public IVendingState selectItem(VendingMachine machine) {
        if (machine.getItemCount() <= 0) {
            System.out.println("Item out of stock");
            machine.setInsertedCoin(0);
            return machine.getSoldOutState();
        }

        if (machine.getInsertedCoin() >= machine.getItemPrice()) {
            System.out.println("Item selected dispensing");
            int change = machine.getInsertedCoin() - machine.getItemPrice();
            if (change > 0) {
                System.out.println("Your change -₹" + Integer.toString(change));
            }
            machine.setInsertedCoin(0);
            return machine.getDispenseState();
        } else {
            int moreCoint = machine.getItemPrice() - machine.getInsertedCoin();
            System.out.println("Needed More coin..₹" + Integer.toString(moreCoint));
            return machine.getHasCoinState();
        }
    }

    @Override
    public IVendingState dispense(VendingMachine machine) {
        System.out.println("Select Item first");
        return machine.getHasCoinState();
    }

    @Override
    public IVendingState refill(VendingMachine machine, int quantity) {
        System.out.println("Cant refill in this state");
        return machine.getHasCoinState();
    }

    @Override
    public IVendingState returnCoin(VendingMachine machine) {
        System.out.println("Returning coint");
        machine.setInsertedCoin(0);
        return machine.getNoCoinState();
    }

    @Override
    public String getStateName() {
        return name;
    }
}
