package main.java.enums;

import java.util.Arrays;

public enum SimulatorCommand {
    START("start", "запустить симуляцию"),
    PAUSE("pause", "приостановить симуляцию"),
    RESUME("resume", "возобновить симуляцию"),
    STOP("stop", "остановить симуляцию"),
    STATUS("status", "показать статус"),
    EXIT("exit", "выйти из программы");

    private final String value;
    private final String description;

    SimulatorCommand(String value, String description) {
        this.value = value;
        this.description = description;
    }

    public String getValue() {
        return value;
    }

    public String getDescription() {
        return description;
    }

    public static SimulatorCommand of(String value) {
        return Arrays.stream(values())
                .filter(simulatorCommand -> simulatorCommand.value.equalsIgnoreCase(value))
                .findFirst()
                .orElse(null);
    }
}
