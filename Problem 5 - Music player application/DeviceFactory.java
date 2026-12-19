public class DeviceFactory{
    public IOutputDevice createDevice(DeviceType d){
        if(d==DeviceType.BT){
            return new BlueToothAdaptor();
        }
        if(d==DeviceType.SPEAKER){
            return new SpeakerAdaptor();
        }
        return new WiredAdaptor();
    }
}