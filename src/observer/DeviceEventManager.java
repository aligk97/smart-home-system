package observer;

import java.util.ArrayList;
import java.util.List;

public class DeviceEventManager implements Subject {
    private final List<DeviceObserver> observers = new ArrayList<DeviceObserver>();

    @Override
    public void subscribe(DeviceObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void unsubscribe(DeviceObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notify(String deviceName, String eventDescription) {
        for (DeviceObserver observer : observers) {
            observer.update(deviceName, eventDescription);
        }
    }
}
