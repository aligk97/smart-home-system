import facade.SmartHomeAssistant;

public class Main {
    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("  SMART HOME CONTROLLER - TEST SCENARIOS");
        System.out.println("============================================");

        SmartHomeAssistant alexa = new SmartHomeAssistant();
        alexa.printStatus();

        System.out.println("\n>>> TEST 1: Activate Film Mode");
        alexa.activateMode("film");
        alexa.printStatus();

        System.out.println("\n>>> TEST 2: Undo Film Mode (back to initial state)");
        alexa.undo();
        alexa.printStatus();

        System.out.println("\n>>> TEST 3: Activate Date Mode");
        alexa.activateMode("date");
        alexa.printStatus();

        alexa.undo();

        System.out.println("\n>>> TEST 4: Film -> Party -> Undo (Party reverts, Film stays)");
        alexa.activateMode("film");
        alexa.activateMode("party");
        System.out.println("\n  -- State AFTER Party --");
        alexa.printStatus();
        alexa.undo();
        System.out.println("\n  -- State AFTER Undo (should be Film state) --");
        alexa.printStatus();

        System.out.println("\n>>> TEST 5: Undo on empty stack (graceful)");
        SmartHomeAssistant freshAlexa = new SmartHomeAssistant();
        freshAlexa.undo();

        System.out.println("\n============================================");
        System.out.println("  ALL TESTS COMPLETED");
        System.out.println("============================================");
    }
}
