
import java.util.HashMap;

public class BirdFactory{
    

    static HashMap<String, BirdFlyWeight> birdMap = new HashMap<>();

    public static BirdFlyWeight getBird(int length,int width, String colur){
        String key = Integer.toString(length)+"_"+Integer.toString(width)+"_"+colur;

        if(!birdMap.containsKey(key)){
            System.err.println("Preparing new Bird");
            BirdFlyWeight newBird = new BirdFlyWeight(length,width,colur);
            birdMap.put(key,newBird);
        }
        
        return birdMap.get(key);
    }

    static int getBirdFlyWeightCount(){
        return birdMap.size();
    }
}