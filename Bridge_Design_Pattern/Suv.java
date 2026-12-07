public class Suv implements Car{
    Engine eng;
    
    Suv(Engine eng){
        this.eng=eng;
    }

    public Suv() {
    }
    @Override
    public void drive(){
        System.err.println("Driving SUV..");
        eng.start();
    }
}