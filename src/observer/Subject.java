package observer;

public interface Subject {
    void subscribe(DeviceObserver observer);

    void unsubscribe(DeviceObserver observer);

    void notify(String deviceName, String eventDescription);
}
