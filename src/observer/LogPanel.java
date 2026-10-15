package observer;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LogPanel implements DeviceObserver {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");
    private final List<String> eventLogs = new ArrayList<String>();

    @Override
    public void update(String deviceName, String eventDescription) {
        String timestamp = LocalTime.now().format(FORMATTER);
        String logEntry = "[LOG " + timestamp + "] " + deviceName + " " + eventDescription;
        eventLogs.add(logEntry);
        System.out.println(logEntry);
    }

    public void printLogs() {
        System.out.println("\n--- Event Logs ---");
        if (eventLogs.isEmpty()) {
            System.out.println("No event logs yet.");
        } else {
            for (String log : eventLogs) {
                System.out.println(log);
            }
        }
        System.out.println("------------------");
    }

    public List<String> getEventLogs() {
        return Collections.unmodifiableList(eventLogs);
    }
}
