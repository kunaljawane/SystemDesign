

class BirdContext{
    int posx;
    int posy;
    int velx;
    int vely;
    BirdFlyWeight bird;

    public BirdContext(BirdFlyWeight bird,int posx,int posy,int velx,int vely) {
        this.bird=bird;
        this.posx=posx;
        this.posy=posy;
        this.velx=velx;
        this.vely=vely;
    }

    public void renderBird(){
        
        System.out.println(bird.render(posx,posy,velx,vely));
    }

    
}