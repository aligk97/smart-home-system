import java.util.Scanner;

import facade.SmartHomeAssistant;

// Interactive demo: you type a command, it runs the matching facade call.
public class Demo {
    public static void runDemo() {
        SmartHomeAssistant assistant = new SmartHomeAssistant();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Interactive demo. Examples: set 50 | film | party | study | date | temp 22 | undo | status | exit");

        while (true) {
            System.out.print("\n> ");
            String line = scanner.nextLine().trim();
            String[] p = line.split(" ");
            String cmd = p[0];

            if (cmd.equals("set")) {
                assistant.setLight(Integer.parseInt(p[1]));
            } else if (cmd.equals("temp")) {
                assistant.setTemperature(Integer.parseInt(p[1]));
            } else if (cmd.equals("film") || cmd.equals("party") || cmd.equals("study") || cmd.equals("date")) {
                assistant.activateMode(cmd);
            } else if (cmd.equals("undo")) {
                assistant.undo();
            } else if (cmd.equals("status")) {
                assistant.printStatus();
            } else if (cmd.equals("logs")) {
                assistant.viewEventLogs();
            } else if (cmd.equals("exit")) {
                break;
            } else {
                System.out.println("Unknown: " + line);
                continue;
            }

            assistant.printStatus();
                    System.out.println("Interactive demo. Examples: set 50 | film | party | study | date | temp 22 | undo | status | exit");

        }

        scanner.close();
    }
}
