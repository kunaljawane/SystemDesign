public class BlueToothAdaptor implements IOutputDevice{

    BluetoothAudio bt= new BluetoothAudio();   

    @Override
    public void playAudio(Song song){
        System.out.println("Inside adaptor");
        bt.playWithBluetooth(song);
    }
}