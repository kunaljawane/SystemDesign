class Main{
    public static void main(String[] args) {
        //making engines
        PetrolEngine p = new PetrolEngine();
        DieselEngine d = new DieselEngine();
        ElectricEngine e = new ElectricEngine();

        //making car
        Car c1 = new Sedan(e);
        
        c1.drive();
    }
}