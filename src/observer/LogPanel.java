package observer;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class LogPanel implements DeviceObserver {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    @Override
    public void update(String deviceName, String eventDescription) {
        String timestamp = LocalTime.now().format(FORMATTER);
        System.out.println("[LOG " + timestamp + "] " + deviceName + " " + eventDescription);
    }
}
