
public class Main {
    public static void main(String[] args) {

    Demo.runDemo();
      
        // System.out.println("============================================");
        // System.out.println("  SMART HOME CONTROLLER - TEST SCENARIOS");
        // System.out.println("============================================");

        // SmartHomeAssistant alexa = new SmartHomeAssistant();
        // alexa.printStatus();
        // System.out.println("\n>>> TEST 1: Activate Film Mode");
        // alexa.activateMode("film");
        // alexa.printStatus();
        // alexa.setLight(50);
        // alexa.printStatus();
        // alexa.activateMode("film");
        // alexa.printStatus();
        // alexa.viewEventLogs();

        // System.out.println("\n>>> TEST 2: Undo Film Mode");
        // alexa.undo();
        // alexa.printStatus();
        // alexa.undo();
        // alexa.printStatus();

        // System.out.println("\n>>> TEST 3: Activate Date Mode");
        // alexa.activateMode("date");
        // alexa.printStatus();

        // alexa.undo();

        // System.out.println("\n>>> TEST 4: Film -> Party -> Undo x2 (back to initial)");
        // alexa.activateMode("film");
        // alexa.activateMode("party");
        // System.out.println("\n  -- State AFTER Party --");
        // alexa.printStatus();
        // alexa.undo();
        // System.out.println("\n  -- State AFTER 1st Undo (should be Film state) --");
        // alexa.printStatus();
        // alexa.undo();
        // System.out.println("\n  -- State AFTER 2nd Undo (should be initial state) --");
        // alexa.printStatus();

        // System.out.println("\n>>> TEST 5: Undo on empty stack (graceful)");
        // SmartHomeAssistant freshAlexa = new SmartHomeAssistant();
        // freshAlexa.undo();

        // System.out.println("\n>>> TEST 6: Film Mode + individual setLight(50) (only light changes)");
        // SmartHomeAssistant homeAlexa = new SmartHomeAssistant();
        // homeAlexa.activateMode("film");
        // System.out.println("\n  -- State AFTER Film Mode --");
        // homeAlexa.printStatus();
        // homeAlexa.setLight(50);
        // System.out.println("\n  -- State AFTER setLight(50) (only Light differs, rest stays Film) --");
        // homeAlexa.printStatus();

        // System.out.println("\n>>> TEST 7: Unknown Mode (graceful error)");
        // SmartHomeAssistant testAlexa = new SmartHomeAssistant();
        // testAlexa.activateMode("xyz");

        // System.out.println("\n============================================");
        // System.out.println("  ALL TESTS COMPLETED");
        // System.out.println("============================================");
    }


}
