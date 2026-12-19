public class DeviceManager{

    IOutputDevice device;
    DeviceFactory fact;
    public static DeviceManager instance;

    private DeviceManager(){
        fact = new DeviceFactory();
    }

    public static DeviceManager getInstance(){
        if(instance==null){
            instance = new DeviceManager();
        }
        return instance;
    }

    public void connect(DeviceType d){
        System.out.println("Connecting to Device...");
        device = fact.createDevice(d);
    }

    public IOutputDevice getDevice(){
        return device;
    }
}