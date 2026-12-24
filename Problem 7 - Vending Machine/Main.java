
public class Main {

    public static void main(String[] args) {

        System.out.println("===== TEST 1: NORMAL PURCHASE =====");

        VendingMachine machine = new VendingMachine(5, 20);

        machine.printStatus();

        machine.insert(10);
        machine.insert(10);

        machine.selectItem();
        machine.dispense();

        machine.printStatus();


        System.out.println("\n===== TEST 2: INSUFFICIENT BALANCE =====");

        machine.insert(10);
        machine.selectItem();

        machine.printStatus();

        machine.returnCoin();
        machine.printStatus();


        System.out.println("\n===== TEST 3: PURCHASE WITH CHANGE =====");

        machine.insert(50);
        machine.selectItem();
        machine.dispense();

        machine.printStatus();


        System.out.println("\n===== TEST 4: DISPENSE WITHOUT PAYMENT =====");

        machine.dispense();


        System.out.println("\n===== TEST 5: SELECT WITHOUT PAYMENT =====");

        machine.selectItem();


        System.out.println("\n===== TEST 6: RETURN COIN WITHOUT PAYMENT =====");

        machine.returnCoin();


        System.out.println("\n===== TEST 7: REFILL MACHINE =====");

        machine.refill(5);
        machine.printStatus();


        System.out.println("\n===== TEST 8: REFILL WHILE HAS COIN =====");

        machine.insert(10);
        machine.refill(5);
        machine.returnCoin();


        System.out.println("\n===== TEST 9: SOLD OUT CONDITION =====");

        VendingMachine emptyMachine = new VendingMachine(1, 20);

        emptyMachine.insert(20);
        emptyMachine.selectItem();
        emptyMachine.dispense();

        emptyMachine.printStatus();


        System.out.println("\n===== TEST 10: OPERATIONS WHEN SOLD OUT =====");

        emptyMachine.insert(20);
        emptyMachine.selectItem();
        emptyMachine.dispense();
        emptyMachine.returnCoin();


        System.out.println("\n===== TEST 11: REFILL SOLD OUT MACHINE =====");

        emptyMachine.refill(3);
        emptyMachine.printStatus();

        emptyMachine.insert(20);
        emptyMachine.selectItem();
        emptyMachine.dispense();

        emptyMachine.printStatus();


        System.out.println("\n===== TEST 12: INVALID COIN / REFILL =====");

        VendingMachine testMachine = new VendingMachine(5, 20);

        testMachine.insert(-10);
        testMachine.insert(0);
        testMachine.refill(-5);

        testMachine.printStatus();
    }
}
