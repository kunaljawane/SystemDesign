public class Main{
    public static void main(String[] args) {

        BirdFlyWeight bird1 = BirdFactory.getBird(10, 5, "pink");
        BirdContext BirdC1 = new BirdContext(bird1, 2, 3, 4, 1);

        BirdFlyWeight bird2 = BirdFactory.getBird(10, 5, "blue");
        BirdContext BirdC2 = new BirdContext(bird2, 5, 6, 2, 3);

        BirdFlyWeight bird3 = BirdFactory.getBird(10, 5, "pink");
        BirdContext BirdC3 = new BirdContext(bird3, 8, 9, 1, 2);

        BirdFlyWeight bird4 = BirdFactory.getBird(10, 5, "pink");
        BirdContext BirdC4 = new BirdContext(bird4, 8, 9, 1, 2);

        BirdC1.renderBird();
        BirdC2.renderBird();
        BirdC3.renderBird();
        BirdC4.renderBird();


        System.out.println(BirdFactory.getBirdFlyWeightCount());
        
    }
}