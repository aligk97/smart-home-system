package observer;

import java.util.ArrayList;
import java.util.List;

public class DeviceEventManager {
    private final List<DeviceObserver> observers = new ArrayList<DeviceObserver>();

    public void subscribe(DeviceObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void unsubscribe(DeviceObserver observer) {
        observers.remove(observer);
    }

    public void notify(String deviceName, String eventDescription) {
        for (DeviceObserver observer : observers) {
            observer.update(deviceName, eventDescription);
        }
    }
}
