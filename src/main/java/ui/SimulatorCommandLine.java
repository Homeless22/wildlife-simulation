package main.java.ui;

import main.java.SimulatorEngine;
import main.java.enums.SimulatorCommand;

import java.util.Arrays;
import java.util.Scanner;

public class SimulatorCommandLine {
    private final SimulatorEngine simulatorEngine;
    private final Scanner scanner;

    public SimulatorCommandLine(SimulatorEngine simulatorEngine) {
        this.simulatorEngine = simulatorEngine;
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("===== Симулятор дикой природы =====");
        System.out.println("Доступные команды:");
        Arrays.stream(SimulatorCommand.values()).forEach(command -> {
            System.out.println("  " + command.getValue() + "  - " + command.getDescription());
        });

        while (true) {
            System.out.print("\nВведите команду: ");
            SimulatorCommand simulatorCommand = SimulatorCommand.of(scanner.nextLine().trim().toLowerCase());

            switch (simulatorCommand) {
                case START:
                    simulatorEngine.startSimulation();
                    break;
                case PAUSE:
                    simulatorEngine.pauseSimulation();
                    break;
                case RESUME:
                    simulatorEngine.resumeSimulation();
                    break;
                case STOP:
                    simulatorEngine.stopSimulation();
                    break;
                case STATUS:
                    simulatorEngine.showStatus();
                    break;
                case EXIT:
                    simulatorEngine.shutdown();
                    System.out.println("Работа программы симуляции заверщена");
                    return;
                default:
                    System.out.println("Неизвестная команда: " + simulatorCommand);
            }
        }
    }
}
