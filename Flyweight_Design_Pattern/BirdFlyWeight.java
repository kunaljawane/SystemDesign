public class BirdFlyWeight{
     int length;
     int width;
     String colur;

    public BirdFlyWeight(int length,int width,String colur) {
        this.length=length;
        this.width=width;
        this.colur=colur;
    }

    public String render(int posx,int posy,int velx,int vely){
        return "Bird - "   +
        Integer.toString(length) + " | " +  Integer.toString(width) + " | " + colur  +" | "+
        Integer.toString(posx) + " | " + Integer.toString(posy) + " | " + Integer.toString(velx) + " | " + 
        Integer.toString(vely) + "  ";
                   
    }

    
}