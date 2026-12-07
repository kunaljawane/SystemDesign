public class Sedan implements Car{
    Engine eng;
    
    Sedan(Engine eng){
        this.eng=eng;
    }

    public Sedan() {
    }
    @Override
    public void drive(){
        System.err.println("Driving Sedan..");
        eng.start();
    }
}