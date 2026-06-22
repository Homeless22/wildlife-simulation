import main.java.SimulatorEngine;
import main.java.ui.SimulatorCommandLine;
import main.java.ui.SimulatorUI;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class WildlifeSimulationApp {
    public static void main(String[] args) {
        SimulatorEngine engine = new SimulatorEngine();
        SimulatorCommandLine  commandLine = new SimulatorCommandLine(engine);
        commandLine.run();
        //SimulatorUI ui = new SimulatorUI(engine);
        //ui.init();
    }
}